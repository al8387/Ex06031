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
    boolean valid;
    int copy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tV = findViewById(R.id.tV);
        count = 0;
    }

    public void clicked(View view) {
        count++;
        copy = count;
        valid = true;
        while (copy != 0) {
            if (copy == 7 || copy % 10 == 7) {
                tV.setText("BOOM !");
                valid = false;
                break;
            }
            copy = copy / 10;
        }
        if (count % 7 == 0) {
            tV.setText("BOOM !");
        } else if (valid) {
            tV.setText("This is a click number: " + count);
        }
    }
}