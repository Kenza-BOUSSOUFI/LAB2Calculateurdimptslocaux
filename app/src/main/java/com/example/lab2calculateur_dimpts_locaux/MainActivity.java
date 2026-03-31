package com.example.lab2calculateur_dimpts_locaux;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Déclaration des éléments de l'interface (noms personnalisés)
    private EditText areaField, roomsField;
    private CheckBox poolOption;
    private TextView outputText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison XML <-> Java (ids modifiés)
        areaField = findViewById(R.id.field_area);
        roomsField = findViewById(R.id.field_rooms);
        poolOption = findViewById(R.id.option_pool);
        outputText = findViewById(R.id.text_output);

        // Écouteur du bouton
        findViewById(R.id.btn_estimate).setOnClickListener(v -> calculateTax());
    }

    private void calculateTax() {
        // Lecture des valeurs
        double area = Double.parseDouble(areaField.getText().toString());
        int rooms = Integer.parseInt(roomsField.getText().toString());
        boolean hasPool = poolOption.isChecked();

        // Même logique de calcul (juste noms changés)
        double baseTax = area * 2;
        double extra = rooms * 50 + (hasPool ? 100 : 0);
        double total = baseTax + extra;

        // Affichage
        outputText.setText("Montant estimé : " + total + " DH");
    }
}