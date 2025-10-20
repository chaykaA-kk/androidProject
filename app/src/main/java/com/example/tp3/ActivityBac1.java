package com.example.tp3;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityBac1 extends AppCompatActivity {

    private static final int COLOR_REQUEST_CODE = 1; // To identify the result
    private LinearLayout layoutBackground;
    private Button btnChangeColor;
    private TextView textQuote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bac1);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.bac1), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get views
        layoutBackground = findViewById(R.id.bac1);
        btnChangeColor = findViewById(R.id.btnChangeColor);
        textQuote = findViewById(R.id.textQuote);

        // Button click → open second activity
        btnChangeColor.setOnClickListener(v -> {
            Intent intent = new Intent(ActivityBac1.this, ActivityColor.class);
            startActivityForResult(intent, COLOR_REQUEST_CODE);
        });
    }

    // Receive result from ColorChooserActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == COLOR_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            String color = data.getStringExtra("selectedColor");

            switch (color) {
                case "RED":
                    textQuote.setBackgroundColor(Color.RED);
                    break;
                case "GREEN":
                    textQuote.setBackgroundColor(Color.GREEN);
                    break;
                case "BLUE":
                    textQuote.setBackgroundColor(Color.BLUE);
                    break;
                case "YELLOW":
                    textQuote.setBackgroundColor(Color.YELLOW);
                    break;
            }
        }
    }
}
