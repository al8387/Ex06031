package com.example.ex06031;

import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView tV;
    int count;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tV = findViewById(R.id.tV);
        count = 0;
    }

    public void clicked(View view) {
        count++;
        if(count == 6){
            tV.setText("Enough to click. Go to new start!");
            count = 0;
        }
        else
            tV.setText("This is a click number: "+count);
    }
}