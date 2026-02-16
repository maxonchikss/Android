package com.example.practice_21;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText editFullName;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_linear);

        editFullName = findViewById(R.id.editName);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            String fullName = editFullName.getText().toString().trim();
            if (fullName.isEmpty()) {
                Toast.makeText(this, "Введите ФИО:", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("FULL_NAME", fullName);
            startActivity(intent);
        });
    }
}