package com.example.practice_42;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class ParallelActivity extends AppCompatActivity {

    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_par);

        textView = findViewById(R.id.textViewPar);

        new Thread(() -> runTask("Задача A")).start();
        new Thread(() -> runTask("Задача B")).start();
    }

    private void runTask(String name) {
        runOnUiThread(() -> textView.append(name + " старт\n"));
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        runOnUiThread(() -> textView.append(name + " завершена\n"));
    }
}