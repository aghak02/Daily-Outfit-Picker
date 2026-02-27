package com.example.dailyoutfitpicker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.squareup.picasso.Picasso;
import java.util.Random;

public class OutfitActivity extends AppCompatActivity {

    private ImageView outfitImageView;
    private Button btnRegenerate;


    private int[] clothesImages = {R.drawable.pant, R.drawable.shirts, R.drawable.dress};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_outfit);


        outfitImageView = findViewById(R.id.outfit_image);
        btnRegenerate = findViewById(R.id.btnRegenerate);


        btnRegenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (outfitImageView != null) {
                    Random random = new Random();
                    int randomIndex = random.nextInt(clothesImages.length);
                    int selectedImage = clothesImages[randomIndex];


                    Picasso.get()
                            .load(selectedImage)
                            .into(outfitImageView);
                }
            }
        });
    }
}