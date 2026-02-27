package com.example.dailyoutfitpicker;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

    public class view_closet extends AppCompatActivity {

    private ListView closetListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_closet);


        closetListView = findViewById(R.id.closetListView);

        if (closetListView == null) {
            Toast.makeText(this, "خطأ: لم يتم العثور على ListView في التصميم", Toast.LENGTH_LONG).show();
            return;
        }

        loadClothesFromStorage();
    }

    private void loadClothesFromStorage() {
        try {
            SharedPreferences sharedPref = getSharedPreferences("MyCloset", MODE_PRIVATE);
            String savedItems = sharedPref.getString("clothes_names", "");

            if (savedItems == null || savedItems.isEmpty()) {
                Toast.makeText(this, "الخزانة فارغة حالياً", Toast.LENGTH_SHORT).show();
                return;
            }

            String[] itemsArray = savedItems.split(",");
            if (itemsArray.length > 0) {
                ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1, itemsArray);
                closetListView.setAdapter(adapter);
            }
        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}