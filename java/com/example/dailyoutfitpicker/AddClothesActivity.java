package com.example.dailyoutfitpicker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class AddClothesActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private ImageView ivImagePreview;
    private Uri imageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_clothes);

        ivImagePreview = findViewById(R.id.ivImagePreview);
        Button btnChooseImage = findViewById(R.id.btnChooseImage);
        Button btnSaveItem = findViewById(R.id.btnSaveItem);
        Spinner spinnerType = findViewById(R.id.spinnerType);
        Spinner spinnerColor = findViewById(R.id.spinnerColor);


        btnChooseImage.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setType("image/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            startActivityForResult(intent, PICK_IMAGE_REQUEST);
        });


        btnSaveItem.setOnClickListener(v -> {
            String selectedType = spinnerType.getSelectedItem().toString();

             
            SharedPreferences sharedPref = getSharedPreferences("MyCloset", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPref.edit();

 
            String oldList = sharedPref.getString("clothes_names", "");
            String itemName = null;
            String newList = oldList + itemName + ",";

            editor.putString("clothes_names", newList);
            editor.apply();
            Toast.makeText(this, "Saved: " + selectedType, Toast.LENGTH_SHORT).show();
            finish();
        });
    }



    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData();
            ivImagePreview.setImageURI(imageUri);
        }
    }
}