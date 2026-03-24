package com.example.practice_42;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class SequentialActivity extends AppCompatActivity {

    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seq);

        textView = findViewById(R.id.textViewSeq);

        new Thread(() -> {
            runTask("Задача 1");
            runTask("Задача 2");
            runTask("Задача 3");
        }).start();
    }

    private void runTask(String name) {
        runOnUiThread(() -> textView.append(name + " старт\n"));
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        runOnUiThread(() -> textView.append(name + " завершена\n"));
    }
}