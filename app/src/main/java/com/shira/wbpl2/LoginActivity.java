package com.shira.wbpl2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    TextView btnPlayer, btnCoach;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        btnPlayer = findViewById(R.id.btnPlayer);
        btnCoach = findViewById(R.id.btnCoach);

        // Player
        btnPlayer.setOnClickListener(v -> {

            Intent intent = new Intent(
                    LoginActivity.this,
                    SignInActivity.class);

            intent.putExtra("role", "player");

            startActivity(intent);
        });

        // Coach
        btnCoach.setOnClickListener(v -> {

            Intent intent = new Intent(
                    LoginActivity.this,
                    SignInActivity.class);

            intent.putExtra("role", "coach");

            startActivity(intent);
        });
    }
}