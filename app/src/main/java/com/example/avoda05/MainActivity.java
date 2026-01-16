package com.example.avoda05;

import static com.example.avoda05.R.id.lir;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button lir;
    private int Count;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lir = findViewById(R.id.lir);





    }

    public void clickme(View view) {
        Count++;
        if (Count==7) {
            lir.setText("Enough to click. Go to new start!");
            Count = 0;
        } else {
                lir.setText("This is a click number"+Count);
            }
        }

    }
