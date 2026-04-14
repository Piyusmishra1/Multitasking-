package com.example.multitasking;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class WebViewActivity extends AppCompatActivity {

    EditText searchInput;
    WebView webView;
    Button searchButton, backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);

        searchInput = findViewById(R.id.searchInput);
        webView = (WebView) findViewById(R.id.webView);
        searchButton = findViewById(R.id.searchButton);
        backButton = findViewById(R.id.backButton);


        searchButton.setOnClickListener(v -> {
            String query = searchInput.getText().toString().trim();
            if (!query.isEmpty()) {
                String url = "https://www.google.com/search?q=" + query.replace(" ", "+");
                webView.loadUrl(url);
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(WebViewActivity.this, Allfunctionpage.class);
                startActivity(i);
                finish();
            }
        });
    }
}
