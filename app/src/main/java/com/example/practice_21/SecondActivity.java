package com.example.practice_21;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;public class SecondActivity extends AppCompatActivity {
    private EditText editGroup;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_relative);

        // Получаем данные из предыдущей активности
        String fullName = getIntent().getStringExtra("FULL_NAME");
        if (fullName != null) {
            Toast.makeText(this, "Привет, " + fullName + "!", Toast.LENGTH_SHORT).show();
        }

        editGroup = findViewById(R.id.editGroup);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            String group = editGroup.getText().toString().trim();
            if (group.isEmpty()) {
                Toast.makeText(this, "Введите номер группы!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);
            intent.putExtra("FULL_NAME", fullName);
            intent.putExtra("GROUP", group);
            startActivity(intent);
        });
    }
}