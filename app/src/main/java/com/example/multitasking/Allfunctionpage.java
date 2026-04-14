package com.example.multitasking;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Allfunctionpage extends AppCompatActivity {
    TextView camera,videoview,webview,calculator,tts,torch,bluetooth,wifi;
    ImageButton back;
    Button b1,b2;

    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_allfunctionpage);
        camera=(TextView) findViewById(R.id.textView5);
        videoview=(TextView) findViewById(R.id.textView6);
        webview=(TextView) findViewById(R.id.textView8);
        calculator=(TextView) findViewById(R.id.textView7);
        b1 = (Button)findViewById(R.id.button10);
        b2=(Button) findViewById(R.id.button11);
        tts=(TextView) findViewById(R.id.textView10);
        back=(ImageButton) findViewById(R.id.imageButton3);
        torch=(TextView) findViewById(R.id.textView9);
        bluetooth=(TextView) findViewById(R.id.textView11);
        wifi=(TextView) findViewById(R.id.textView12);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(Allfunctionpage.this,Quizapp.class);
                startActivity(i);
                finish();
                Toast.makeText(Allfunctionpage.this, "Welcome to Quiz App", Toast.LENGTH_SHORT).show();
            }
        });

        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i =new Intent(Allfunctionpage.this,Music.class);
                startActivity(i);
                finish();
                Toast.makeText(Allfunctionpage.this, "Welcome to Music App", Toast.LENGTH_SHORT).show();
            }
        });


        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i9=new Intent(Allfunctionpage.this,Welcomepage.class);
                startActivity(i9);
                finish();
                Toast.makeText(Allfunctionpage.this, "You are ready to Log out", Toast.LENGTH_SHORT).show();
            }
        });
        camera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Allfunctionpage.this,Camera.class);
                startActivity(i);
                finish();
                Toast.makeText(Allfunctionpage.this, "Welcome to Camera app", Toast.LENGTH_SHORT).show();
            }
        });
        videoview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i2=new Intent(Allfunctionpage.this,Videoview.class);
                startActivity(i2);
                finish();
                Toast.makeText(Allfunctionpage.this, "Welcome to Video View app", Toast.LENGTH_SHORT).show();
            }
        });
        webview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i3=new Intent(Allfunctionpage.this,WebViewActivity.class);
                startActivity(i3);
                finish();
                Toast.makeText(Allfunctionpage.this, "Welcome to Web View app", Toast.LENGTH_SHORT).show();
            }
        });
        calculator.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i4=new Intent(Allfunctionpage.this,Calculator.class);
                startActivity(i4);
                finish();
                Toast.makeText(Allfunctionpage.this, "Welcome to Calculator app", Toast.LENGTH_SHORT).show();
            }
        });
        tts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i5=new Intent(Allfunctionpage.this,TextToSpeechActivity.class);
                startActivity(i5);
                finish();
                Toast.makeText(Allfunctionpage.this, "Welcome to Text-to-Speech app", Toast.LENGTH_SHORT).show();
            }
        });
        torch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i6=new Intent(Allfunctionpage.this,Torch.class);
                startActivity(i6);
                finish();
                Toast.makeText(Allfunctionpage.this, "Welcome to Torch app", Toast.LENGTH_SHORT).show();
            }
        });
        bluetooth.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i7=new Intent(Allfunctionpage.this,Bluetooth.class);
                startActivity(i7);
                finish();
                Toast.makeText(Allfunctionpage.this, "Welcome to Bluetooth app", Toast.LENGTH_SHORT).show();
            }
        });
        wifi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i8=new Intent(Allfunctionpage.this,Wifi.class);
                startActivity(i8);
                finish();
                Toast.makeText(Allfunctionpage.this, "Welcome to Wifi app", Toast.LENGTH_SHORT).show();
            }
        });
    }
}