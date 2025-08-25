package com.example.Rightsy;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;


import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;

import android.webkit.WebSettings;
import android.webkit.WebView;


public class Car_Web extends AppCompatActivity {

           private WebView webView;
        @SuppressLint("MissingInflatedId")
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.orangeStatusBar));

            }
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_car_web);
            webView = findViewById(R.id.CarWeb);


        // Enable JavaScript (optional)
            WebSettings webSettings = webView.getSettings();
            webSettings.setJavaScriptEnabled(true);
            webSettings.setDomStorageEnabled(true); // Enable DOM Storage

            // Load Unity game HTML file (assuming the Unity game is exported to HTML5)
            webView.loadUrl("https://exodus007.itch.io/cargame2d/");
    }

    // Handle back button press to navigate back in WebView
    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}

