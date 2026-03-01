package com.example.practice_3_1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class ExerciseAdapter
        extends RecyclerView.Adapter<ExerciseAdapter.ViewHolder> {

    ArrayList<Exercise> list;

    public ExerciseAdapter(ArrayList<Exercise> list) {
        this.list = list;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imageView;
        TextView textView;

        public ViewHolder(View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.img);
            textView = itemView.findViewById(R.id.txt);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(
            ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(
                        parent.getContext())
                .inflate(R.layout.item_exercise,
                        parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            ViewHolder holder, int position) {

        Exercise ex = list.get(position);
        holder.textView.setText(ex.name);
        holder.imageView.setImageResource(ex.image);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}