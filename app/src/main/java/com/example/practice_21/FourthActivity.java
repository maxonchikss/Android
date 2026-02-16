package com.example.practice_21;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
public class FourthActivity extends AppCompatActivity {
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_frame);

        TextView tvResult = findViewById(R.id.tvResult);

        // Получаем данные из интента (если пришли напрямую)
        Intent intent = getIntent();
        if (intent.hasExtra("FULL_NAME")) {
            displayResult(
                    intent.getStringExtra("FULL_NAME"),
                    intent.getStringExtra("GROUP"),
                    intent.getStringExtra("AGE"),
                    intent.getStringExtra("GRADE")
            );
        }
    }

    private void displayResult(String name, String group, String age, String grade) {
        String result = String.format(
                "🎓 Ваши данные:\n\nФИО: %s\nГруппа: %s\nВозраст: %s лет\nОценка: %s ⭐",
                name, group, age, grade
        );
        textViewResult.setText(result);
    }
}
