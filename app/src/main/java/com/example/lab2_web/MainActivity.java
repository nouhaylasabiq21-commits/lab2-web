package com.example.lab2_web;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText surfaceInput, piecesInput;
    CheckBox piscineCheckbox;
    TextView resultBase, resultSupp, resultTotal;
    Button calculButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison avec les éléments XML
        surfaceInput = findViewById(R.id.input_surface);
        piecesInput = findViewById(R.id.input_pieces);
        piscineCheckbox = findViewById(R.id.checkbox_piscine);

        resultBase = findViewById(R.id.result_base);
        resultSupp = findViewById(R.id.result_supp);
        resultTotal = findViewById(R.id.result_total);

        calculButton = findViewById(R.id.button_calcul);

        // Action du bouton
        calculButton.setOnClickListener(v -> calculer());
    }

    private void calculer() {

        String surfaceText = surfaceInput.getText().toString();
        String piecesText = piecesInput.getText().toString();

        if(surfaceText.isEmpty() || piecesText.isEmpty()){
            resultTotal.setText("Veuillez remplir tous les champs");
            return;
        }

        double surface = Double.parseDouble(surfaceText);
        int pieces = Integer.parseInt(piecesText);
        boolean piscine = piscineCheckbox.isChecked();

        double impotBase = surface * 2;
        double supplement = pieces * 50;

        if (piscine) {
            supplement += 100;
        }

        double total = impotBase + supplement;

        resultBase.setText("Impôt de base : " + impotBase + " DH");
        resultSupp.setText("Impôt supplémentaire : " + supplement + " DH");
        resultTotal.setText("Impôt total : " + total + " DH");
    }

}
