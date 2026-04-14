package com.example.multitasking;

import android.annotation.SuppressLint;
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

public class CreateAccount extends AppCompatActivity {

    EditText nameInput, emailInput, passwordInput;
    Button createButton, loginButton;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_createaccount);

        nameInput = findViewById(R.id.editText3);
        emailInput = findViewById(R.id.editText4);
        passwordInput = findViewById(R.id.editText5);
        createButton = findViewById(R.id.button3);
        loginButton = findViewById(R.id.button4);

        loginButton.setOnClickListener(view -> {
            Intent intent = new Intent(CreateAccount.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        createButton.setOnClickListener(view -> {
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(CreateAccount.this, "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(CreateAccount.this, "Invalid email format", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 6) {
                Toast.makeText(CreateAccount.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                SQLiteDatabase db = openOrCreateDatabase("userinfo", MODE_PRIVATE, null);
                db.execSQL("DROP TABLE IF EXISTS info");
                db.execSQL("CREATE TABLE IF NOT EXISTS info (name VARCHAR, email VARCHAR, password VARCHAR)");

                Cursor cursor = db.rawQuery("SELECT * FROM info WHERE email = ?", new String[]{email});

                if (cursor.getCount() > 0) {
                    Toast.makeText(CreateAccount.this, "User already exists", Toast.LENGTH_SHORT).show();
                } else {
                    db.execSQL("INSERT INTO info (name, email, password) VALUES (?, ?, ?)",
                            new Object[]{name, email, password});
                    Toast.makeText(CreateAccount.this, "Account created successfully", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(CreateAccount.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                }

                cursor.close();

            } catch (Exception e) {
                Toast.makeText(CreateAccount.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
