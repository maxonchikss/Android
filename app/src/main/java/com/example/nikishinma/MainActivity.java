package com.example.nikishinma;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;


public class MainActivity extends AppCompatActivity {
    private EditText editFullName, editGroup, editAge;
    private static final String TAG = "@MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate!!!!!!!!");

        editFullName = findViewById(R.id.editFullName);
        editGroup = findViewById(R.id.editGroup);
        editAge = findViewById(R.id.editAge);

        Button buttonSubmit = findViewById(R.id.buttonGoProgrammatic);
        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);

                // Передаём данные через ключ-значение
                intent.putExtra("FULL_NAME", editFullName.getText().toString());
                intent.putExtra("GROUP", editGroup.getText().toString());
                intent.putExtra("AGE", editAge.getText().toString());
                startActivity(intent);
            }
        ;})
    ;}

    public void onGoToSecondActivity(View view) {
        Intent intent = new Intent(this, MainActivity2.class);
        startActivity(intent);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart!!!!!!!!");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume!!!!!!!");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause!!!!!!!!!!");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop!!!!!!!!");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy!!!!!!!!!!");
    }
}