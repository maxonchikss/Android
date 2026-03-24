package com.example.practice_62;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;

import org.json.JSONObject;

import java.io.FileInputStream;
import java.io.InputStreamReader;

public class SecondActivity extends AppCompatActivity {

    TextView text;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        text = findViewById(R.id.text);

        StringBuilder result = new StringBuilder();

        Cursor cursor = getContentResolver().query(
                Uri.parse("content://com.example.practice_62.provider/users"),
                null, null, null, null
        );

        if (cursor != null) {
            while (cursor.moveToNext()) {
                result.append(cursor.getString(0)).append(" ")
                        .append(cursor.getString(1)).append(" ")
                        .append(cursor.getString(2)).append("\n");
            }
            cursor.close();
        }

        try {
            FileInputStream fis = openFileInput("fitness.json");
            InputStreamReader reader = new InputStreamReader(fis);
            StringBuilder jsonText = new StringBuilder();
            int c;
            while ((c = reader.read()) != -1) {
                jsonText.append((char) c);
            }

            JSONObject json = new JSONObject(jsonText.toString());

            result.append("\nJSON:\n");
            result.append(json.getString("name")).append("\n");
            result.append(json.getString("age")).append("\n");
            result.append(json.getString("weight")).append("\n");
            result.append(json.getString("goal")).append("\n");
            result.append(json.getString("experience"));

        } catch (Exception e) {
            e.printStackTrace();
        }

        text.setText(result.toString());
    }
}