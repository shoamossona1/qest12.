package com.example.qest12;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView tvWinner;
    TextView tvRedResult;
    TextView tvBlueResult;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        Intent gi = getIntent();
        int blueScore = gi.getIntExtra("blueScore", 0);
        int redScore = gi.getIntExtra("redScore", 0);

        tvWinner = findViewById(R.id.tvWinner);
        tvBlueResult = findViewById(R.id.tvBlueResult);
        tvRedResult = findViewById(R.id.tvRedResult);
        btnBack = findViewById(R.id.btnBack);

        tvBlueResult.setText("Blue: " + blueScore);
        tvRedResult.setText("Red: " + redScore);

        if (blueScore > redScore) {
            tvWinner.setText("blue is the winner");
        } else if (blueScore == redScore) {
            tvWinner.setText("tie");
        } else {
            tvWinner.setText("red is the winner");
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ResultActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
