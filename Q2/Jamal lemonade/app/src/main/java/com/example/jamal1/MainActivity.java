package com.example.jamal1;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_STEP = "lemon_step";
    private static final String KEY_SQUEEZE_COUNT = "squeeze_count";

    private static final int STEP_SELECT = 1;
    private static final int STEP_SQUEEZE = 2;
    private static final int STEP_DRINK = 3;
    private static final int STEP_RESTART = 4;

    private final Random random = new Random();

    private int currentStep = STEP_SELECT;
    private int squeezeCount = 0;

    private ImageView ivLemon;
    private TextView tvLemonInstruction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            currentStep = savedInstanceState.getInt(KEY_STEP, STEP_SELECT);
            squeezeCount = savedInstanceState.getInt(KEY_SQUEEZE_COUNT, 0);
        }

        MaterialCardView cardLemon = findViewById(R.id.cardLemon);
        ivLemon = findViewById(R.id.ivLemon);
        tvLemonInstruction = findViewById(R.id.tvLemonInstruction);

        updateUI();

        cardLemon.setOnClickListener(v -> {
            if (currentStep == STEP_SELECT) {
                squeezeCount = random.nextInt(3) + 2;
                currentStep = STEP_SQUEEZE;
            } else if (currentStep == STEP_SQUEEZE) {
                squeezeCount--;
                if (squeezeCount <= 0) {
                    squeezeCount = 0;
                    currentStep = STEP_DRINK;
                }
            } else if (currentStep == STEP_DRINK) {
                currentStep = STEP_RESTART;
            } else {
                currentStep = STEP_SELECT;
            }
            updateUI();
        });
    }

    private void updateUI() {
        if (currentStep == STEP_SELECT) {
            ivLemon.setImageResource(R.drawable.lemon_tree);
            tvLemonInstruction.setText(getString(R.string.lemon_select));
        } else if (currentStep == STEP_SQUEEZE) {
            ivLemon.setImageResource(R.drawable.lemon_squeeze);
            tvLemonInstruction.setText(getString(R.string.lemon_squeeze_left, squeezeCount));
        } else if (currentStep == STEP_DRINK) {
            ivLemon.setImageResource(R.drawable.lemon_drink);
            tvLemonInstruction.setText(getString(R.string.lemon_drink));
        } else {
            ivLemon.setImageResource(R.drawable.lemon_restart);
            tvLemonInstruction.setText(getString(R.string.lemon_restart));
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_STEP, currentStep);
        outState.putInt(KEY_SQUEEZE_COUNT, squeezeCount);
    }
}