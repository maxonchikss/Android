package com.example.practice_61;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.*;
import android.widget.Button;
import android.widget.ImageView;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends AppCompatActivity {

    WebView webView;
    MediaPlayer mediaPlayer;
    ImageView imageView;
    Button btnAnimate, btnNotify, btnDelayedNotify, btnPlayMusic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        imageView = findViewById(R.id.imageView);
        btnAnimate = findViewById(R.id.btnAnimate);
        btnNotify = findViewById(R.id.btnNotify);
        btnDelayedNotify = findViewById(R.id.btnDelayedNotify);
        btnPlayMusic = findViewById(R.id.btnPlayMusic);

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

        btnNotify.setOnClickListener(v -> {
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "default")
                    .setSmallIcon(R.drawable.ic_launcher_foreground)
                    .setContentTitle("Фитнес уведомление")
                    .setContentText("Не забудьте сделать разминку!")
                    .setPriority(NotificationCompat.PRIORITY_DEFAULT);

            NotificationManagerCompat manager = NotificationManagerCompat.from(this);
            manager.notify(1, builder.build());
        });

        btnDelayedNotify.setOnClickListener(v -> {
            Intent intent = new Intent(this, NotificationReceiver.class);
            PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, System.currentTimeMillis() + 5000, pendingIntent);
        });

        btnPlayMusic.setOnClickListener(v -> {
            if (mediaPlayer == null) {
                mediaPlayer = MediaPlayer.create(this, android.net.Uri.parse("https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"));
            }
            mediaPlayer.start();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}