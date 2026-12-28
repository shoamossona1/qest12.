package com.example.qest12;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

    Intent gi = getIntent();
    int blueScore = gi.getIntExtra("blueScore",0);
    int redScore = gi.getIntExtra("redScore",0);





    }
}
