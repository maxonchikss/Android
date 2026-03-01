package com.example.practice_3_1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    String[] categories = {
            "Спина",
            "Руки",
            "Ноги",
            "Жимы",
            "Пресс"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listCategories);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                categories);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this,
                    ExercisesActivity.class);
            intent.putExtra("category", categories[position]);
            startActivity(intent);
        });

        Button btnRecycler = findViewById(R.id.btnRecycler);
        Button btnScroll = findViewById(R.id.btnScroll);
        Button btnSpinner = findViewById(R.id.btnSpinner);

        btnRecycler.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RecyclerActivity.class);
            startActivity(intent);
        });

        btnScroll.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ScrollActivity.class);
            startActivity(intent);
        });

        btnSpinner.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SpinnerActivity.class);
            startActivity(intent);
        });
    }
}