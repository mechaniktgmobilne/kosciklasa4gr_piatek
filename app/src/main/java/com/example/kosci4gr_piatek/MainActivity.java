package com.example.kosci4gr_piatek;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
private Button buttonRzuc;
private Button buttonReset;
private TextView textViewWynik;
private TextView textViewWynikSuma;
private ImageView[] imagesView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        buttonReset = findViewById(R.id.button2);
        buttonRzuc = findViewById(R.id.button);
        textViewWynik = findViewById(R.id.textView);
        textViewWynikSuma = findViewById(R.id.textView2);
        imagesView = new ImageView[]{
                findViewById(R.id.imageView),
                findViewById(R.id.imageView2),
                findViewById(R.id.imageView3),
                findViewById(R.id.imageView4),
                findViewById(R.id.imageView5)
        };
        int [] obrazyDoWyswietlenia = new int[]{
                R.drawable.question,
                R.drawable.k1,
                R.drawable.k2,
                R.drawable.k3,
                R.drawable.k4,
                R.drawable.k5,
                R.drawable.k6
        };


    }
}