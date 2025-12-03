package com.example.mathquiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView number1Text, number2Text, resultText;
    private Button btnPlus, btnMinus, btnMultiply, btnGenerate;

    private int number1;
    private int number2;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Récupération des vues
        number1Text = findViewById(R.id.number1Text);
        number2Text = findViewById(R.id.number2Text);
        resultText  = findViewById(R.id.resultText);

        btnPlus     = findViewById(R.id.btnPlus);
        btnMinus    = findViewById(R.id.btnMinus);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnGenerate = findViewById(R.id.btnGenerate);

        // Générer les nombres au démarrage
        generateNumbers();

        // Gestion des clics
        btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int res = number1 + number2;
                resultText.setText(String.valueOf(res));
            }
        });

        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int res = number1 - number2;
                resultText.setText(String.valueOf(res));
            }
        });

        btnMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int res = number1 * number2;
                resultText.setText(String.valueOf(res));
            }
        });

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateNumbers();
                resultText.setText(getString(R.string.number_placeholder));
            }
        });
    }

    // Génère deux nombres aléatoires entre 111 et 999 inclus
    private void generateNumbers() {
        number1 = randomIntBetween(111, 999);
        number2 = randomIntBetween(111, 999);
        number1Text.setText(String.valueOf(number1));
        number2Text.setText(String.valueOf(number2));
    }

    private int randomIntBetween(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }
}
