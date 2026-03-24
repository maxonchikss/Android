package com.example.practice_42;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import org.json.JSONObject;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class ImageActivity extends AppCompatActivity {

    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image);

        imageView = findViewById(R.id.imageView);
        Button button = findViewById(R.id.btnLoad);

        button.setOnClickListener(v -> loadImage());
    }

    private void loadImage() {
        new Thread(() -> {
            try {
                URL url = new URL("https://random.dog/woof.json");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.connect();

                InputStream is = conn.getInputStream();
                Scanner scanner = new Scanner(is).useDelimiter("\\A");
                String json = scanner.hasNext() ? scanner.next() : "";

                JSONObject obj = new JSONObject(json);
                String imageUrl = obj.getString("url");

                if (imageUrl.endsWith(".mp4") || imageUrl.endsWith(".webm")) return;

                InputStream imgStream = new URL(imageUrl).openStream();
                Bitmap bitmap = BitmapFactory.decodeStream(imgStream);

                runOnUiThread(() -> imageView.setImageBitmap(bitmap));

            } catch (Exception ignored) {}
        }).start();
    }
}