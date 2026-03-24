package com.example.practice_51;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

import java.io.*;

public class ReaderActivity extends AppCompatActivity {

    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reader);

        textView = findViewById(R.id.textView);

        String name = getIntent().getStringExtra("fileName");

        try {
            File file = new File(getExternalFilesDir(null), name);
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            StringBuilder sb = new StringBuilder();
            while ((line = br.readLine()) != null) sb.append(line).append("\n");
            textView.setText(sb.toString());
        } catch (Exception ignored) {}
    }
}