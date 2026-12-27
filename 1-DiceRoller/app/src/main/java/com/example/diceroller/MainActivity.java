package com.example.diceroller;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private static final String KEY_DICE_VALUE = "dice_value";

    private final int[] diceImages = {
            R.drawable.dice_1, R.drawable.dice_2, R.drawable.dice_3,
            R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6
    };

    private ImageView diceImage;
    private int diceValue = 1;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImage = findViewById(R.id.dice_image);

        if (savedInstanceState != null) {
            diceValue = savedInstanceState.getInt(KEY_DICE_VALUE, 1);
        }
        showDice();
    }

    public void rollDice(View view) {
        diceValue = random.nextInt(6) + 1;
        showDice();
    }

    private void showDice() {
        diceImage.setImageResource(diceImages[diceValue - 1]);
        diceImage.setContentDescription(getString(R.string.dice_description, diceValue));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_DICE_VALUE, diceValue);
    }
}
