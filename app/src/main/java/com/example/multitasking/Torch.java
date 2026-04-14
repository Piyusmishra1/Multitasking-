package com.example.multitasking;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class Torch extends AppCompatActivity {

    ImageButton torchButton;
    boolean isTorchOn = false;
    CameraManager cameraManager;
    String cameraId;
    Button b1;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_torch);

        torchButton = findViewById(R.id.torchButton);
        b1=(Button) findViewById(R.id.button6);
        cameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);

        try {
            cameraId = cameraManager.getCameraIdList()[0];
        } catch (CameraAccessException e) {
        }

        torchButton.setOnClickListener(v -> {
            isTorchOn = !isTorchOn;
            try {
                cameraManager.setTorchMode(cameraId, isTorchOn);
                if (isTorchOn) {
                    torchButton.setImageResource(R.drawable.torch_on);
                } else {
                    torchButton.setImageResource(R.drawable.torch_off);
                }
            } catch (CameraAccessException e) {
            }
        });
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Torch.this,Allfunctionpage.class);
                startActivity(i);
                finish();
            }
        });
    }
}
