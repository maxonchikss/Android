package com.example.practice_3_1;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ExercisesActivity extends AppCompatActivity {

    ListView listView;
    EditText editText;
    Button btnAdd;

    ArrayList<String> exercises;
    ArrayAdapter<String> adapter;
    String category;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercises);

        listView = findViewById(R.id.listExercises);
        editText = findViewById(R.id.editExercise);
        btnAdd = findViewById(R.id.btnAdd);

        category = getIntent().getStringExtra("category");

        exercises = new ArrayList<>();

        switch (category) {
            case "Жимы":
                exercises.add("Жим лёжа");
                exercises.add("Жим гантелей на наклонной");
                exercises.add("Армейский жим");
                break;

            case "Спина":
                exercises.add("Тяга штанги");
                exercises.add("Подтягивания");
                break;

            case "Руки":
                exercises.add("Сгибание на бицепс");
                break;

            case "Ноги":
                exercises.add("Приседания");
                break;

            case "Пресс":
                exercises.add("Скручивания");
                break;
        }

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                exercises);

        listView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            if (category.equals("Жимы")) {
                String newEx = editText.getText().toString();
                if (!newEx.isEmpty()) {
                    exercises.add(newEx);
                    adapter.notifyDataSetChanged();
                    editText.setText("");
                }
            }
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            if (category.equals("Жимы")) {
                exercises.remove(position);
                adapter.notifyDataSetChanged();
            }
            return true;
        });
    }
}