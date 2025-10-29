package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText username = findViewById(R.id.username);
        EditText password = findViewById(R.id.password);
        TextView tvMessage = findViewById(R.id.tvMessage);
        Button loginBtn = findViewById(R.id.loginBtn);
        Button btnReset = findViewById(R.id.btnReset);
        TextView registerLink = findViewById(R.id.registerLink);
        TextView forgotLink = findViewById(R.id.forgotLink);

        // Login -> open HomeActivity (Landing)
        loginBtn.setOnClickListener(v -> {
            String user = username.getText().toString().trim();
            String pass = password.getText().toString().trim();

            if (user.isEmpty()) {
                Toast.makeText(this, "Enter username", Toast.LENGTH_SHORT).show();
                return;
            }
            if (pass.isEmpty()) {
                Toast.makeText(this, "Enter password", Toast.LENGTH_SHORT).show();
                return;
            }

            // hard-coded credentials for assignment
            if (user.equals("Ubaid") && pass.equals("Ubaid123")) {
                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                intent.putExtra("username", user); // optional
                startActivity(intent);
                finish(); // prevents going back to login
            } else {
                tvMessage.setText("Invalid username or password!");
                Toast.makeText(this, "Login failed", Toast.LENGTH_SHORT).show();
            }
        });

        // Reset button -> open ResetPasswordActivity directly
        btnReset.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ResetPasswordActivity.class);
            startActivity(intent);
        });

        // Forgot -> open ForgotPasswordActivity directly
        forgotLink.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ForgotPasswordActivity.class);
            startActivity(intent);
        });

        // Register -> open RegisterActivity
        registerLink.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}
