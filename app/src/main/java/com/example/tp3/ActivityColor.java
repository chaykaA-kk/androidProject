package com.example.tp3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityColor extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_color);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.color), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get all color buttons
        Button btnRed = findViewById(R.id.btnRed);
        Button btnGreen = findViewById(R.id.btnGreen);
        Button btnBlue = findViewById(R.id.btnBlue);
        Button btnYellow = findViewById(R.id.btnYellow);

        // Each button sends back a color name to the first activity
        btnRed.setOnClickListener(v -> sendColorBack("RED"));
        btnGreen.setOnClickListener(v -> sendColorBack("GREEN"));
        btnBlue.setOnClickListener(v -> sendColorBack("BLUE"));
        btnYellow.setOnClickListener(v -> sendColorBack("YELLOW"));
    }

    // This method creates an intent with the selected color and sends it back
    private void sendColorBack(String color) {
        Intent resultIntent = new Intent();
        resultIntent.putExtra("selectedColor", color);
        setResult(RESULT_OK, resultIntent);
        finish(); // close the activity and return to the previous one
    }
}
