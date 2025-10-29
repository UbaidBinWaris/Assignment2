package com.example.assignment2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    EditText regUser, regPass, regConfirm;
    Button registerBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        regUser = findViewById(R.id.regUser);
        regPass = findViewById(R.id.regPass);
        regConfirm = findViewById(R.id.regConfirm);
        registerBtn = findViewById(R.id.registerBtn);

        registerBtn.setOnClickListener(v -> {
            String u = regUser.getText().toString().trim();
            String p = regPass.getText().toString().trim();
            String c = regConfirm.getText().toString().trim();

            if (u.isEmpty() || p.isEmpty() || c.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!p.equals(c)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // For assignment we just show success and return to login
            Toast.makeText(this, "Registered successfully — return to login", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
