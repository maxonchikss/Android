package com.example.practice_3_1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class RecyclerActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Exercise> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        list = new ArrayList<>();
        list.add(new Exercise("Жим лёжа",
                R.drawable.ic_launcher_foreground));
        list.add(new Exercise("Приседания",
                R.drawable.ic_launcher_foreground));
        list.add(new Exercise("Подтягивания",
                R.drawable.ic_launcher_foreground));

        ExerciseAdapter adapter =
                new ExerciseAdapter(list);

        recyclerView.setAdapter(adapter);
    }
}