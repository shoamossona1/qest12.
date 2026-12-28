package com.example.qest12;

import android.annotation.SuppressLint;
import android.content.Intent;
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
    TextView tVRed;
    Button btnRed;
    Button btnBlue ;
    int mone;
    int mone2;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tV=(TextView) findViewById(R.id.tvScore);
        tVRed=(TextView) findViewById(R.id.tvScoreRed);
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
    mone2+=2;
    tVRed.setText("" + mone2);
    }

    public void go(View view){

        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("blueScore",mone);
        intent.putExtra("redScore",mone2);
        startActivity(intent);

    }
}