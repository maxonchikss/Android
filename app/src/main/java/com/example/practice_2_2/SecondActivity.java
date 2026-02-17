package com.example.practice_2_2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
public class SecondActivity extends AppCompatActivity {

    private TextView tvFirstName, tvLastName;
    private EditText etSubject;
    private ActivityResultLauncher<Intent> launcher; // для третьей Activity

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvFirstName = findViewById(R.id.tvFirstName);
        tvLastName = findViewById(R.id.tvLastName);
        etSubject = findViewById(R.id.etSubject);
        Button btnEnterInfo = findViewById(R.id.btnEnterInfo);

        // Получение данных из первой Activity
        Intent intent = getIntent();
        tvFirstName.setText(intent.getStringExtra("FIRST_NAME"));
        tvLastName.setText(intent.getStringExtra("LAST_NAME"));

        // Регистрация ActivityResultLauncher
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if(result.getResultCode() == Activity.RESULT_OK) {
                        Intent data = result.getData();
                        if(data != null) {
                            String scheduleInfo = data.getStringExtra("SCHEDULE_INFO");
                            Toast.makeText(this, "Время занятия успешно передано: " + scheduleInfo, Toast.LENGTH_LONG).show();
                        }
                    }
                });

        btnEnterInfo.setOnClickListener(v -> {
            String subject = etSubject.getText().toString();
            Intent intent3 = new Intent(SecondActivity.this, ThirdActivity.class);
            intent3.putExtra("SUBJECT", subject);
            launcher.launch(intent3);
        });
    }
}

