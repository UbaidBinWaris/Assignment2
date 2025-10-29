package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {
    EditText emailInput;
    Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        emailInput = findViewById(R.id.emailInput);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            String u = emailInput.getText().toString().trim();
            if (u.isEmpty()) {
                Toast.makeText(this, "Enter username/email", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class);
            intent.putExtra("username", u);
            startActivity(intent);
        });
    }
}
