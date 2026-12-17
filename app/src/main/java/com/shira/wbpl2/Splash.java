package com.shira.wbpl2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Splash extends AppCompatActivity {

    ImageView logo;
    TextView appName, slogan;

    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        logo = findViewById(R.id.logo);
        appName = findViewById(R.id.appName);
        slogan = findViewById(R.id.slogan);

        appName.setVisibility(View.INVISIBLE);
        slogan.setVisibility(View.INVISIBLE);

        // Logo animation
        Animation logoAnim = AnimationUtils.loadAnimation(
                this, R.anim.logo_animation);

        logo.startAnimation(logoAnim);

        // App name animation
        handler.postDelayed(() -> {

            appName.setVisibility(View.VISIBLE);

            Animation nameAnim = AnimationUtils.loadAnimation(
                    this, R.anim.text_animation);

            appName.startAnimation(nameAnim);

        }, 1000);

        // Slogan animation
        handler.postDelayed(() -> {

            slogan.setVisibility(View.VISIBLE);

            Animation sloganAnim = AnimationUtils.loadAnimation(
                    this, R.anim.text_animation);

            slogan.startAnimation(sloganAnim);

        }, 1800);

        // Move to login screen
        handler.postDelayed(() -> {

            Intent intent = new Intent(
                    Splash.this,
                    LoginActivity.class);

            startActivity(intent);
            finish();

        }, 4000);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}