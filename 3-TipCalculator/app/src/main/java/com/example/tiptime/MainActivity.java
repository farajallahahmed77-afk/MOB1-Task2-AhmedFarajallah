package com.example.tiptime;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.switchmaterial.SwitchMaterial;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private EditText editBill;
    private EditText editTipPercent;
    private SwitchMaterial switchRoundUp;
    private TextView textTipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editBill = findViewById(R.id.edit_bill);
        editTipPercent = findViewById(R.id.edit_tip_percent);
        switchRoundUp = findViewById(R.id.switch_round_up);
        textTipResult = findViewById(R.id.text_tip_result);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };
        editBill.addTextChangedListener(watcher);
        editTipPercent.addTextChangedListener(watcher);

        switchRoundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {
        double bill = parseNumber(editBill.getText().toString());
        double percent = parseNumber(editTipPercent.getText().toString());

        double tip = bill * percent / 100;
        if (switchRoundUp.isChecked()) {
            tip = Math.ceil(tip);
        }

        String formatted = NumberFormat.getCurrencyInstance(Locale.US).format(tip);
        textTipResult.setText(getString(R.string.tip_amount, formatted));
    }

    private double parseNumber(String text) {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
