package com.example.dailyoutfitpicker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnPick = findViewById(R.id.btnPick);
        Button btnView = findViewById(R.id.btnView);

        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(this, com.example.dailyoutfitpicker.AddClothesActivity.class));
        });

        btnPick.setOnClickListener(v -> {
            startActivity(new Intent(this, OutfitActivity.class));

        });

        btnView.setOnClickListener(v -> {
            startActivity(new Intent(this, view_closet.class));
        });
    }
}