package com.example.practice_2_2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ThirdActivity extends AppCompatActivity {

    private EditText etDay, etTime, etComment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        etDay = findViewById(R.id.etDay);
        etTime = findViewById(R.id.etTime);
        etComment = findViewById(R.id.etComment);
        Button btnOk = findViewById(R.id.btnOk);

        btnOk.setOnClickListener(v -> {
            String scheduleInfo = "День: " + etDay.getText().toString() +
                    ", Время: " + etTime.getText().toString() +
                    ", Комментарий: " + etComment.getText().toString();

            Intent resultIntent = new Intent();
            resultIntent.putExtra("SCHEDULE_INFO", scheduleInfo);
            setResult(Activity.RESULT_OK, resultIntent);
            finish(); // возврат во вторую Activity
        });
    }
}

