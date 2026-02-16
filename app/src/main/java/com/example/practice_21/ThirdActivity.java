package com.example.practice_21;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class ThirdActivity extends AppCompatActivity {
    private EditText editAge, editGrade;

    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_constraint);

        // Получаем данные
        String fullName = getIntent().getStringExtra("FULL_NAME");
        String group = getIntent().getStringExtra("GROUP");

        editAge = findViewById(R.id.editAge);
        editGrade = findViewById(R.id.editGrade);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            String ageStr = editAge.getText().toString().trim();
            String gradeStr = editGrade.getText().toString().trim();

            if (ageStr.isEmpty() || gradeStr.isEmpty()) {
                Toast.makeText(this, "Заполните все поля!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Возвращаем данные обратно через setResult
            Intent resultIntent = new Intent();
            resultIntent.putExtra("FULL_NAME", fullName);
            resultIntent.putExtra("GROUP", group);
            resultIntent.putExtra("AGE", ageStr);
            resultIntent.putExtra("GRADE", gradeStr);
            setResult(RESULT_OK, resultIntent);
            finish(); // закрываем текущую активность
        });
    }
}
