package com.example.tp3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class page2 extends AppCompatActivity {

    TextView textInfos;
    Button btnOk, btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page2);

        textInfos = findViewById(R.id.text1);
        btnOk = findViewById(R.id.bt1);
        btnRetour = findViewById(R.id.bt2);

        Intent intent = getIntent();
        String nom = intent.getStringExtra("nom");
        String age = intent.getStringExtra("age");
        String site = intent.getStringExtra("site");
        String tel = intent.getStringExtra("tel");

        String message=nom+", "+age+", "+site+", "+tel;
        textInfos.setText(message);

        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent3 = new Intent(page2.this, activity3.class);
                startActivity(intent3);
            }
        });

        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
     });

}
}