package com.example.practice_61;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    WebView webView;
    MediaPlayer mediaPlayer;
    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        createChannel();
        requestPermission();

        webView = findViewById(R.id.webView);
        imageView = findViewById(R.id.imageView);

        Button btnAnimate = findViewById(R.id.btnAnimate);
        Button btnNotify = findViewById(R.id.btnNotify);
        Button btnDelayed = findViewById(R.id.btnDelayedNotify);
        Button btnMusic = findViewById(R.id.btnPlayMusic);

        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.loadUrl("https://www.fitness.com");

        btnAnimate.setOnClickListener(v -> {
            Animation anim = new TranslateAnimation(0, 0, 0, 300);
            anim.setDuration(1000);
            anim.setRepeatCount(1);
            anim.setRepeatMode(Animation.REVERSE);
            imageView.startAnimation(anim);
        });

        btnNotify.setOnClickListener(v -> sendNotification("Фитнес", "Сделай разминку!", 1));

        btnDelayed.setOnClickListener(v -> {
            new Handler().postDelayed(() ->
                    sendNotification("Фитнес", "Время тренировки!", 2), 5000);
        });

        btnMusic.setOnClickListener(v -> playMusic());
    }

    private void playMusic() {
        try {
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }

            mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioAttributes(
                    new AudioAttributes.Builder()
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
            );

            mediaPlayer.setDataSource("https://file-examples.com/storage/fe1b7b9b3f4042afe7c6c9e/2017/11/file_example_MP3_700KB.mp3");

            mediaPlayer.setOnPreparedListener(MediaPlayer::start);
            mediaPlayer.prepareAsync();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendNotification(String title, String text, int id) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "channel1")
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(title)
                .setContentText(text)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        NotificationManagerCompat.from(this).notify(id, builder.build());
    }

    private void createChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "channel1",
                    "Fitness",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            getSystemService(NotificationManager.class).createNotificationChannel(channel);
        }
    }

    private void requestPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
        }
    }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        super.onDestroy();
    }
}