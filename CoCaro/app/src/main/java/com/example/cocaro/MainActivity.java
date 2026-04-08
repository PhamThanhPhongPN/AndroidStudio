package com.hutech.tictoetoygame;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    int Winer = -1;
    int startGame = 0;
    int ActivePlayer = 1;

    Button btPlayAgain;
    TextView txtShowresult;

    ArrayList<Integer> Player1 = new ArrayList<>();
    ArrayList<Integer> Player2 = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btPlayAgain = findViewById(R.id.btPlayAgain);
        txtShowresult = findViewById(R.id.txtShowresult);

        btPlayAgain.setOnClickListener(v -> {
            if (startGame == 1) {
                PlayAgain();
                startGame = 0;
                btPlayAgain.setText("Bắt đầu");
            } else {
                startGame = 1;
                btPlayAgain.setText("Chơi lại");
            }
        });
    }

    public void btClick(View view) {
        Button btSelected = (Button) view;
        int CellID = Integer.parseInt(btSelected.getResources()
                .getResourceEntryName(btSelected.getId())
                .replace("bt", ""));

        if (Winer == -1 && startGame == 1 && btSelected.getText().toString().equals("")) {
            PlayGame(CellID, btSelected);
        }
    }

    void PlayGame(int CellID, Button btSelected) {

        if (ActivePlayer == 1) {
            btSelected.setText("X");
            btSelected.setBackgroundColor(Color.GREEN);
            Player1.add(CellID);
            ActivePlayer = 2;
        } else {
            btSelected.setText("O");
            btSelected.setBackgroundColor(Color.BLUE);
            Player2.add(CellID);
            ActivePlayer = 1;
        }

        CheckWiner();

        if (Winer == 1) {
            ShowResult("Player 1 thắng!");
        } else if (Winer == 2) {
            ShowResult("Player 2 thắng!");
        } else if (Winer == 0) {
            ShowResult("Hòa!");
        }
    }

    void ShowResult(String message) {
        txtShowresult.setVisibility(View.VISIBLE);
        txtShowresult.setText(message);
    }

    void PlayAgain() {
        Player1.clear();
        Player2.clear();
        Winer = -1;
        ActivePlayer = 1;
        txtShowresult.setVisibility(View.INVISIBLE);
    }

    void CheckWiner() {

        int[][] wins = {
                {1,2,3},{4,5,6},{7,8,9},
                {1,4,7},{2,5,8},{3,6,9},
                {1,5,9},{3,5,7}
        };

        for (int[] win : wins) {
            if (Player1.contains(win[0]) &&
                    Player1.contains(win[1]) &&
                    Player1.contains(win[2])) {
                Winer = 1;
            }

            if (Player2.contains(win[0]) &&
                    Player2.contains(win[1]) &&
                    Player2.contains(win[2])) {
                Winer = 2;
            }
        }

        if (Player1.size() + Player2.size() == 9 && Winer == -1) {
            Winer = 0;
        }
    }
}