package com.shira.wbpl2;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import android.graphics.Color;
import android.content.res.ColorStateList;
import android.util.Patterns;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText firstName, lastName, email;
    EditText teamName, password, confirmPassword;
    Button btnRegister, btnBack;
    TextView registerTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        firstName = findViewById(R.id.firstName);
        lastName = findViewById(R.id.lastName);
        email = findViewById(R.id.email);
        teamName = findViewById(R.id.teamName);
        password = findViewById(R.id.password);
        confirmPassword = findViewById(R.id.confirmPassword);

        btnRegister = findViewById(R.id.btnRegister);
        btnBack = findViewById(R.id.btnBack);
        registerTitle = findViewById(R.id.registerTitle);

        String role = getIntent().getStringExtra("role");

        if ("coach".equals(role)) {

            registerTitle.setText("הרשמת מאמנת");

            btnRegister.setBackgroundTintList(
                    ColorStateList.valueOf(
                            Color.parseColor("#A17ACC")
                    )
            );

        } else {

            registerTitle.setText("הרשמת שחקנית");
        }

        btnBack.setOnClickListener(v -> finish());

        btnRegister.setOnClickListener(v -> {

            if (firstName.getText().toString().trim().isEmpty()) {
                firstName.setError("הכניסי שם פרטי");

            } else if (lastName.getText().toString().trim().isEmpty()) {
                lastName.setError("הכניסי שם משפחה");

            } else if (!Patterns.EMAIL_ADDRESS.matcher(
                    email.getText().toString().trim()).matches()) {
                email.setError("הכניסי אימייל תקין");

            } else if (teamName.getText().toString().trim().isEmpty()) {
                teamName.setError("הכניסי שם קבוצה");

            } else if (password.getText().length() < 6) {
                password.setError("לפחות 6 תווים");

            } else if (!password.getText().toString().equals(
                    confirmPassword.getText().toString())) {
                confirmPassword.setError("הסיסמאות אינן תואמות");

            } else {

                Toast.makeText(this,
                        "כל הפרטים תקינים!",
                        Toast.LENGTH_SHORT).show();

                finish();
            }
        });
    }
}