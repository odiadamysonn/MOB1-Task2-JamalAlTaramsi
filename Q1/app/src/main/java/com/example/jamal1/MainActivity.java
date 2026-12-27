package com.example.jamal1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_DICE_ROLL = "dice_roll";

    private final Random random = new Random();
    private final int[] diceDrawables = {
            R.drawable.dice_1,
            R.drawable.dice_2,
            R.drawable.dice_3,
            R.drawable.dice_4,
            R.drawable.dice_5,
            R.drawable.dice_6
    };

    private int currentRoll = 1;
    private ImageView ivDice;
    private TextView tvDiceValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            currentRoll = savedInstanceState.getInt(KEY_DICE_ROLL, 1);
        }

        ivDice = findViewById(R.id.ivDice);
        tvDiceValue = findViewById(R.id.tvDiceValue);
        Button btnRoll = findViewById(R.id.btnRoll);

        updateDiceUI();

        btnRoll.setOnClickListener(v -> {
            currentRoll = random.nextInt(6) + 1;
            updateDiceUI();
        });
    }

    private void updateDiceUI() {
        ivDice.setImageResource(diceDrawables[currentRoll - 1]);
        ivDice.setContentDescription(getString(R.string.dice_value_format, currentRoll));
        tvDiceValue.setText(getString(R.string.dice_value_format, currentRoll));
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_DICE_ROLL, currentRoll);
    }
}