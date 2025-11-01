package com.example.kalkulatorbmi;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText weightInput;
    EditText heightInput;
    Button calculateButton;
    Button clearButton;
    TextView resultText;
    TextView interpretationText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        weightInput = findViewById(R.id.weightInput);
        heightInput = findViewById(R.id.heightInput);
        calculateButton = findViewById(R.id.calculateButton);
        clearButton = findViewById(R.id.clearButton);
        resultText = findViewById(R.id.resultText);
        interpretationText = findViewById(R.id.interpretationText);

        SharedPreferences prefs = getSharedPreferences("bmi_prefs", MODE_PRIVATE);
        String savedWeight = prefs.getString("waga", "");
        String savedHeight = prefs.getString("wzrost", "");
        weightInput.setText(savedWeight);
        heightInput.setText(savedHeight);

        calculateButton.setOnClickListener(v -> {
            String wagaStr = weightInput.getText().toString();
            String wzrostStr = heightInput.getText().toString();

            float waga = Float.parseFloat(wagaStr);
            float wzrost = Float.parseFloat(wzrostStr) / 100; // cm → m

            float bmi = waga / (wzrost * wzrost);
            resultText.setText("Twoje BMI: " + String.format("%.2f", bmi));

            String opis;
            if (bmi < 18.5f) {
                opis = "Niedowaga";
            } else if (bmi < 25f) {
                opis = "Waga prawidłowa";
            } else if (bmi < 30f) {
                opis = "Nadwaga";
            } else {
                opis = "Otyłość";
            }
            interpretationText.setText(opis);

            SharedPreferences.Editor editor = getSharedPreferences("bmi_prefs", MODE_PRIVATE).edit();
            editor.putString("waga", wagaStr);
            editor.putString("wzrost", wzrostStr);
            editor.apply();
        });

        clearButton.setOnClickListener(v -> {
            weightInput.setText("");
            heightInput.setText("");
            resultText.setText("");
            interpretationText.setText("");
        });
    }
}
