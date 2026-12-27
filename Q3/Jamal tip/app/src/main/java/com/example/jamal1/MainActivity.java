package com.example.jamal1;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_BILL = "bill_input";
    private static final String KEY_TIP = "tip_input";
    private static final String KEY_ROUND_UP = "round_up";

    private TextInputEditText etBillAmount;
    private TextInputEditText etTipPercent;
    private MaterialSwitch swRoundUp;
    private TextView tvTipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etBillAmount = findViewById(R.id.etBillAmount);
        etTipPercent = findViewById(R.id.etTipPercent);
        swRoundUp = findViewById(R.id.swRoundUp);
        tvTipResult = findViewById(R.id.tvTipResult);

        if (savedInstanceState != null) {
            etBillAmount.setText(savedInstanceState.getString(KEY_BILL, ""));
            etTipPercent.setText(savedInstanceState.getString(KEY_TIP, ""));
            swRoundUp.setChecked(savedInstanceState.getBoolean(KEY_ROUND_UP, false));
        }

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateAndDisplayTip();
            }

            @Override
            public void afterTextChanged(Editable s) { }
        };

        etBillAmount.addTextChangedListener(watcher);
        etTipPercent.addTextChangedListener(watcher);
        swRoundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateAndDisplayTip());

        calculateAndDisplayTip();
    }

    private void calculateAndDisplayTip() {
        double bill = parseDouble(etBillAmount.getText() != null ? etBillAmount.getText().toString() : "");
        double percent = parseDouble(etTipPercent.getText() != null ? etTipPercent.getText().toString() : "");

        double tip = (percent / 100.0) * bill;
        if (swRoundUp.isChecked()) {
            tip = Math.ceil(tip);
        }

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("en", "IL"));
        format.setCurrency(Currency.getInstance("ILS"));
        String formatted = format.format(tip);

        tvTipResult.setText(getString(R.string.tip_amount_format, formatted));
    }

    private double parseDouble(String raw) {
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            return 0.0;
        }
        try {
            return Double.parseDouble(trimmed);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_BILL, etBillAmount.getText() != null ? etBillAmount.getText().toString() : "");
        outState.putString(KEY_TIP, etTipPercent.getText() != null ? etTipPercent.getText().toString() : "");
        outState.putBoolean(KEY_ROUND_UP, swRoundUp.isChecked());
    }
}