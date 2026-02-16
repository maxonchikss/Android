package com.example.practice_21;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView tvName, tvAge;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_relative);

        tvName = findViewById(R.id.tvName);
        tvAge = findViewById(R.id.tvAge);
        btnBack = findViewById(R.id.btnBack);

        User user = (User) getIntent().getSerializableExtra("user");

        tvName.setText(user.getName());
        tvAge.setText(String.valueOf(user.getAge()));

        btnBack.setOnClickListener(v -> {
            finish();
        });
    }
}
