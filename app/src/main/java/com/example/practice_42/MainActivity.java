package com.example.practice_42;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSeq = findViewById(R.id.btnSeq);
        Button btnPar = findViewById(R.id.btnPar);
        Button btnImg = findViewById(R.id.btnImg);

        btnSeq.setOnClickListener(v -> startActivity(new Intent(this, SequentialActivity.class)));
        btnPar.setOnClickListener(v -> startActivity(new Intent(this, ParallelActivity.class)));
        btnImg.setOnClickListener(v -> startActivity(new Intent(this, ImageActivity.class)));
    }
}