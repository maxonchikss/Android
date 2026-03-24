package com.example.practice_41;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);

        Button serviceBtn = findViewById(R.id.btnService);
        Button alertBtn = findViewById(R.id.btnAlert);
        Button dateBtn = findViewById(R.id.btnDate);
        Button timeBtn = findViewById(R.id.btnTime);
        Button customBtn = findViewById(R.id.btnCustom);

        serviceBtn.setOnClickListener(v -> {
            startService(new Intent(this, MyService.class));
        });

        alertBtn.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Alert")
                    .setMessage("Перейти на другую Activity?")
                    .setPositiveButton("Да", (dialog, which) -> {
                        startActivity(new Intent(this, SecondActivity.class));
                    })
                    .setNegativeButton("Нет", null)
                    .show();
        });

        dateBtn.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                textView.setText("Дата: " + dayOfMonth + "/" + (month + 1) + "/" + year);
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        timeBtn.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(this, (view, hourOfDay, minute) -> {
                textView.setText("Время: " + hourOfDay + ":" + minute);
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });

        customBtn.setOnClickListener(v -> {
            LayoutInflater inflater = getLayoutInflater();
            View view = inflater.inflate(R.layout.custom_dialog, null);

            EditText input = view.findViewById(R.id.editText);

            new AlertDialog.Builder(this)
                    .setView(view)
                    .setTitle("Custom Dialog")
                    .setPositiveButton("OK", (dialog, which) -> {
                        textView.setText("Введено: " + input.getText().toString());
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }
}