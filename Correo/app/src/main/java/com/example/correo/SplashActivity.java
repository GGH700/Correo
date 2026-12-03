package com.example.correo;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    private MediaPlayer mediaPlayer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        if(mediaPlayer != null)
            mediaPlayer.release();

        mediaPlayer = MediaPlayer.create(this, R.raw.jet);
        mediaPlayer.seekTo(0);
        mediaPlayer.start();
        Thread timer = new Thread() {
            @Override
            public void run() {
                super.run();
                try {
                    sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }finally {
                    Intent abreVentanaPrincipal = new Intent();
                    abreVentanaPrincipal.setClassName("com.example.correo", "com.example.correo.MainActivity");
                    startActivity(abreVentanaPrincipal);
                }
            }
        };
        timer.start();
    }

    @Override
    protected void onPause() {
        super.onPause();
        mediaPlayer.release();
    }
}