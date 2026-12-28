package com.example.qest12;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView tV;
    Button btnRed;
    Button btnBlue ;
    int mone;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tV=(TextView) findViewById(R.id.tvScore);
        btnBlue=(Button) findViewById(R.id.btnBlue);
        btnRed=(Button) findViewById(R.id.btnRed);
        btnBlue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mone++;
                tV.setText("" + mone);
            }
        });



        btnRed.setOnClickListener(this);





        }

    @Override
    public void onClick(View view) {
    mone+=2;
    }
}