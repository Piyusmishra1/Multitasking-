package com.example.multitasking;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText emailInput, passwordInput;
    Button loginButton, createAccountButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        emailInput = findViewById(R.id.editText);
        passwordInput = findViewById(R.id.editTextText);
        loginButton = findViewById(R.id.button);
        createAccountButton = findViewById(R.id.button2);

        createAccountButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, CreateAccount.class);
            startActivity(intent);
            finish();
        });

        loginButton.setOnClickListener(view -> {
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(MainActivity.this, "Please enter a valid email", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                SQLiteDatabase db = openOrCreateDatabase("userinfo", MODE_PRIVATE, null);
                db.execSQL("CREATE TABLE IF NOT EXISTS info (name VARCHAR, email VARCHAR, password VARCHAR)");

                Cursor cursor = db.rawQuery(
                        "SELECT * FROM info WHERE email = ? AND password = ?",
                        new String[]{email, password}
                );

                if (cursor.getCount() > 0) {
                    Toast.makeText(MainActivity.this, "Login successful", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(MainActivity.this, Welcomepage.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(MainActivity.this, "Invalid email or password", Toast.LENGTH_SHORT).show();
                }

                cursor.close();

            } catch (Exception e) {
                Toast.makeText(MainActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
