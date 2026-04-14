package com.example.multitasking;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Videoview extends AppCompatActivity {
    Button b1,b2;
    VideoView v1;
    MediaController m1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_videoview);
        v1=(VideoView) findViewById(R.id.videoView);
        b1=(Button) findViewById(R.id.playButton);
        b2=(Button)findViewById(R.id.backButton) ;
        m1=new MediaController(this);
        m1.setAnchorView(v1);
        v1.setMediaController(m1);
        Uri uri=Uri.parse("android.resource://" + getPackageName() + "/" +R.raw.video);
        v1.setVideoURI(uri);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                v1.start();
            }
        });
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i2=new Intent(Videoview.this,Allfunctionpage.class);
                startActivity(i2);
                finish();
            }
        });
    }
}