package com.example.handsonactivitychapter3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    public static final String EXTRA_MARK = "com.example.gradechecker.MARK";
    public static final String EXTRA_GRADE = "com.example.gradechecker.GRADE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvMark = findViewById(R.id.tvMark);
        TextView tvResult = findViewById(R.id.tvResult);
        TextView tvMessage = findViewById(R.id.tvMessage);
        Button btnBack = findViewById(R.id.btnBack);

        int mark = getIntent().getIntExtra(EXTRA_MARK, 0);
        String grade = getIntent().getStringExtra(EXTRA_GRADE);

        tvMark.setText("Mark: " + mark);
        tvResult.setText("Grade: " + grade);
        tvMessage.setText(mark >= 40 ? "Well done!" : "Try again next time.");

        btnBack.setOnClickListener(v -> finish());

        Button btnShare = findViewById(R.id.btnShare);
        btnShare.setOnClickListener(v -> {
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_TEXT, "My maik is " + mark + ", grade " + grade);
            startActivity(Intent.createChooser(send, "Share result"));
        });
    }
}
