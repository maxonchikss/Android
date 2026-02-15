package com.example.nikishinma;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2_main);

        // Получаем переданные данные
        String fullName = getIntent().getStringExtra("FULL_NAME");
        String group = getIntent().getStringExtra("GROUP");
        String age = getIntent().getStringExtra("AGE");

        // Находим TextView для вывода
        TextView textViewResult = findViewById(R.id.textViewResult);

        // Формируем красивый вывод
        String resultText = "🎓 Ваши данные:\n\n" +
                "ФИО: " + fullName + "\n" +
                "Группа: " + group + "\n" +
                "Возраст: " + age + " лет\n";

        textViewResult.setText(resultText);
    }
}