package com.example.multitasking;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Welcomepage extends AppCompatActivity {
    Button b1;
    ImageButton ib;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcomepage);
        ib=(ImageButton) findViewById(R.id.imageButton3);
        b1=(Button) findViewById(R.id.button7);
        ib.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i2=new Intent(Welcomepage.this,MainActivity.class);
                startActivity(i2);
                finish();
                Toast.makeText(Welcomepage.this, "Log Out Successfully Thankyou🙏", Toast.LENGTH_SHORT).show();
            }
        });
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Welcomepage.this,Allfunctionpage.class);
                startActivity(i);
                finish();
            }
        });

    }
}