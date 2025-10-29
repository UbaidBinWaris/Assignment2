package com.example.assignment2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {
    EditText newPass, confirmPass;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        newPass = findViewById(R.id.newPass);
        confirmPass = findViewById(R.id.confirmPass);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String p = newPass.getText().toString().trim();
            String c = confirmPass.getText().toString().trim();

            if (p.isEmpty() || c.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!p.equals(c)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // For assignment we simply show success and return to login screen
            Toast.makeText(this, "Password updated — return to login", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
