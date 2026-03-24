package com.example.practice_62;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import org.json.JSONObject;

import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {

    EditText name, age, weight, goal, experience;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name);
        age = findViewById(R.id.age);
        weight = findViewById(R.id.weight);
        goal = findViewById(R.id.goal);
        experience = findViewById(R.id.experience);

        Button btnSaveProvider = findViewById(R.id.btnSaveProvider);
        Button btnSaveJson = findViewById(R.id.btnSaveJson);
        Button btnOpenSecond = findViewById(R.id.btnOpenSecond);

        btnSaveProvider.setOnClickListener(v -> {
            ContentValues values = new ContentValues();
            values.put("name", name.getText().toString());
            values.put("age", age.getText().toString());
            values.put("weight", weight.getText().toString());
            values.put("goal", goal.getText().toString());
            values.put("experience", experience.getText().toString());

            getContentResolver().insert(
                    Uri.parse("content://com.example.practice_62.provider/users"),
                    values
            );
        });

        btnSaveJson.setOnClickListener(v -> {
            try {
                JSONObject json = new JSONObject();
                json.put("name", name.getText().toString());
                json.put("age", age.getText().toString());
                json.put("weight", weight.getText().toString());
                json.put("goal", goal.getText().toString());
                json.put("experience", experience.getText().toString());

                FileOutputStream fos = openFileOutput("fitness.json", MODE_PRIVATE);
                fos.write(json.toString().getBytes());
                fos.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        btnOpenSecond.setOnClickListener(v -> {
            startActivity(new Intent(this, SecondActivity.class));
        });
    }
}