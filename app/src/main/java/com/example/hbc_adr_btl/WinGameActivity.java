package com.example.hbc_adr_btl;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WinGameActivity extends AppCompatActivity {

    TextView txtMoneyEarned;
    Button btnReplayFromStart, btnReturnToHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_win_game);

        // Ánh xạ các thành phần giao diện
        txtMoneyEarned = findViewById(R.id.txtMoneyEarned);
        btnReplayFromStart = findViewById(R.id.btnReplayFromStart);
        btnReturnToHome = findViewById(R.id.btnReturnToHome);

        // Lấy số tiền từ Intent và hiển thị
        int totalMoney = getIntent().getIntExtra("total_money", 0);
        txtMoneyEarned.setText("Số tiền bạn đạt được: " + totalMoney + " $");

        // Nút "Chơi lại" -> Quay về PlayGameActivity và chơi từ đầu
        btnReplayFromStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent replayIntent = new Intent(WinGameActivity.this, PlayGameActivity.class);
                replayIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(replayIntent);
                finish();
            }
        });

        // Nút "Back" -> Quay về màn hình chính
        btnReturnToHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent homeIntent = new Intent(WinGameActivity.this, MainActivity.class);
                homeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(homeIntent);
                finish();
            }
        });
    }
}
