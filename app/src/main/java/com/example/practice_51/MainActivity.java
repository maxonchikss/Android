package com.example.practice_51;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.io.*;

public class MainActivity extends AppCompatActivity {

    EditText fileName, content;
    TextView result;
    File file;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fileName = findViewById(R.id.fileName);
        content = findViewById(R.id.content);
        result = findViewById(R.id.result);

        Button create = findViewById(R.id.btnCreate);
        Button append = findViewById(R.id.btnAppend);
        Button read = findViewById(R.id.btnRead);
        Button delete = findViewById(R.id.btnDelete);
        Button open = findViewById(R.id.btnOpenSecond);

        create.setOnClickListener(v -> {
            try {
                file = new File(getExternalFilesDir(null), fileName.getText().toString());
                FileOutputStream fos = new FileOutputStream(file);
                fos.write(content.getText().toString().getBytes());
                fos.close();
            } catch (Exception ignored) {}
        });

        append.setOnClickListener(v -> {
            try {
                FileOutputStream fos = new FileOutputStream(file, true);
                fos.write(content.getText().toString().getBytes());
                fos.close();
            } catch (Exception ignored) {}
        });

        read.setOnClickListener(v -> {
            try {
                BufferedReader br = new BufferedReader(new FileReader(file));
                String line;
                StringBuilder sb = new StringBuilder();
                while ((line = br.readLine()) != null) sb.append(line).append("\n");
                result.setText(sb.toString());
            } catch (Exception ignored) {}
        });

        delete.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Удаление")
                    .setMessage("Удалить файл?")
                    .setPositiveButton("Да", (d, w) -> {
                        if (file != null && file.exists()) {
                            file.delete();
                            result.setText("Файл удален");
                        }
                    })
                    .setNegativeButton("Нет", null)
                    .show();
        });

        open.setOnClickListener(v -> {
            Intent i = new Intent(this, ReaderActivity.class);
            i.putExtra("fileName", fileName.getText().toString());
            startActivity(i);
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putString("name", fileName.getText().toString());
        outState.putString("content", content.getText().toString());
        outState.putString("result", result.getText().toString());
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        fileName.setText(savedInstanceState.getString("name"));
        content.setText(savedInstanceState.getString("content"));
        result.setText(savedInstanceState.getString("result"));
    }
}