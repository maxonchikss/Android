package com.example.practice_52;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText username, id, name, author, year, genre;
    TextView result;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        id = findViewById(R.id.id);
        name = findViewById(R.id.name);
        author = findViewById(R.id.author);
        year = findViewById(R.id.year);
        genre = findViewById(R.id.genre);
        result = findViewById(R.id.result);

        db = new DBHelper(this);

        Button saveUser = findViewById(R.id.btnSaveUser);
        Button getUser = findViewById(R.id.btnGetUser);
        Button deleteUser = findViewById(R.id.btnDeleteUser);

        Button insert = findViewById(R.id.btnInsert);
        Button read = findViewById(R.id.btnRead);
        Button update = findViewById(R.id.btnUpdate);
        Button delete = findViewById(R.id.btnDelete);

        saveUser.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("prefs", MODE_PRIVATE);
            sp.edit().putString("user", username.getText().toString()).apply();
        });

        getUser.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("prefs", MODE_PRIVATE);
            result.setText(sp.getString("user", "нет данных"));
        });

        deleteUser.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("prefs", MODE_PRIVATE);
            sp.edit().remove("user").apply();
        });

        insert.setOnClickListener(v -> {
            db.insertData(name.getText().toString(),
                    author.getText().toString(),
                    year.getText().toString(),
                    genre.getText().toString());
        });

        read.setOnClickListener(v -> {
            result.setText(db.getData());
        });

        update.setOnClickListener(v -> {
            db.updateData(id.getText().toString(),
                    name.getText().toString(),
                    author.getText().toString(),
                    year.getText().toString(),
                    genre.getText().toString());
        });

        delete.setOnClickListener(v -> {
            db.deleteData(id.getText().toString());
        });
    }
}