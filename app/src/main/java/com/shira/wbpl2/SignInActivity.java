package com.shira.wbpl2;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignInActivity extends AppCompatActivity {

    EditText email, password;
    Button btnLogin;
    TextView loginTitle, btnRegister;

    String selectedRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sing_in);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        btnLogin = findViewById(R.id.btnLogin);
        loginTitle = findViewById(R.id.loginTitle);
        btnRegister = findViewById(R.id.btnRegister);

        // Get user role
        selectedRole = getIntent().getStringExtra("role");

        // Change design according to role
        if ("coach".equals(selectedRole)) {

            loginTitle.setText("כניסת מאמנת");

            btnLogin.setBackgroundTintList(
                    ColorStateList.valueOf(
                            Color.parseColor("#9672B0")));

        } else {

            loginTitle.setText("כניסת שחקנית");

            btnLogin.setBackgroundTintList(
                    ColorStateList.valueOf(
                            Color.parseColor("#E8A0BF")));
        }

        // Login button
        btnLogin.setOnClickListener(v -> {

            String userEmail =
                    email.getText().toString().trim();

            String userPassword =
                    password.getText().toString();

            if (userEmail.isEmpty() ||
                    userPassword.isEmpty()) {

                Toast.makeText(
                        SignInActivity.this,
                        "יש למלא את כל השדות",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Move to MainActivity
            Intent intent = new Intent(
                    SignInActivity.this,
                    MainActivity.class
            );

            // Pass user role
            intent.putExtra("role", selectedRole);

            startActivity(intent);
            finish();
        });

        // Register button
        btnRegister.setOnClickListener(v -> {

            Intent intent = new Intent(
                    SignInActivity.this,
                    RegisterActivity.class
            );

            intent.putExtra("role", selectedRole);

            startActivity(intent);
        });

        // Back button
        findViewById(R.id.btnBack)
                .setOnClickListener(v -> finish());
    }
}

