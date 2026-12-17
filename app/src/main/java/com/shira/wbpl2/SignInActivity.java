package com.shira.wbpl2;


import android.content.Intent;
import android.os.Bundle;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignInActivity extends AppCompatActivity {

    TextView loginTitle, btnRegister;
    EditText email, password;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sing_in);
        findViewById(R.id.btnRegister).setOnClickListener(v -> {

            Intent intent = new Intent(
                    SignInActivity.this,
                    RegisterActivity.class);

            intent.putExtra("role",
                    getIntent().getStringExtra("role"));

            startActivity(intent);
        });
        findViewById(R.id.btnBack).setOnClickListener(v -> {
            finish();
        });

        loginTitle = findViewById(R.id.loginTitle);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        // Get user role
        String role = getIntent().getStringExtra("role");

        if ("coach".equals(role)) {

            loginTitle.setText("כניסת מאמנת");

            btnLogin.setBackgroundTintList(
                    ColorStateList.valueOf(
                            Color.parseColor("#A17ACC")
                    )
            );

        } else {

            loginTitle.setText("כניסת שחקנית");

            btnLogin.setBackgroundTintList(
                    ColorStateList.valueOf(
                            Color.parseColor("#D779AA")
                    )
            );
        }

        // Login button
        btnLogin.setOnClickListener(v -> {

            String userEmail =
                    email.getText().toString().trim();

            String userPassword =
                    password.getText().toString();

            if (userEmail.isEmpty()) {

                email.setError("הכניסי כתובת אימייל");

            } else if (userPassword.isEmpty()) {

                password.setError("הכניסי סיסמה");

            } else {

                Toast.makeText(this,
                        "הפרטים הוזנו בהצלחה",
                        Toast.LENGTH_SHORT).show();
            }
        });


    }
}