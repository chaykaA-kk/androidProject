package com.example.tp3;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText editNom, editAge, editSiteWeb, editTelephone;
    Button btnValider;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.forme);

        editNom = findViewById(R.id.editNom);
        editAge = findViewById(R.id.editAge);
        editSiteWeb = findViewById(R.id.editSiteWeb);
        editTelephone = findViewById(R.id.editTelephone);
        btnValider = findViewById(R.id.btnValider);

        btnValider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateFields();
            }
        });

        // Gestion automatique des marges du layout
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.idf), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void validateFields() {
        String nom = editNom.getText().toString().trim();
        String age = editAge.getText().toString().trim();
        String site = editSiteWeb.getText().toString().trim();
        String tel = editTelephone.getText().toString().trim();

        boolean valid = true;

        // Vérification du nom
        if (nom.isEmpty()) {
            verifierChamp(editNom, false);
            valid = false;
        } else {
            verifierChamp(editNom, true);
        }

        // Vérification de l’âge
        try {
            Integer.parseInt(age);
            verifierChamp(editAge, true);
        } catch (NumberFormatException e) {
            verifierChamp(editAge, false);
            valid = false;
        }

        // Vérification du site web
        if (Patterns.WEB_URL.matcher(site).matches()) {
            verifierChamp(editSiteWeb, true);
        } else {
            verifierChamp(editSiteWeb, false);
            valid = false;
        }

        // Vérification du téléphone
        if (Patterns.PHONE.matcher(tel).matches()) {
            verifierChamp(editTelephone, true);
        } else {
            verifierChamp(editTelephone, false);
            valid = false;
        }

        // 👉 Si tout est valide, lancer l’activité suivante
        if (valid) {
            Intent intent = new Intent(MainActivity.this, page2.class);
            intent.putExtra("nom", nom);
            intent.putExtra("age", age);
            intent.putExtra("site", site);
            intent.putExtra("tel", tel);
            startActivity(intent);
        } else {
            Toast.makeText(MainActivity.this, "Veuillez remplir correctement tous les champs ❌", Toast.LENGTH_SHORT).show();
        }
    }

    // ✅ Fonction pour changer la couleur selon validité
    private void verifierChamp(EditText champ, boolean estValide) {
        if (estValide) {
            champ.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
        } else {
            champ.setBackgroundColor(getResources().getColor(android.R.color.holo_red_light));
        }
    }
}
