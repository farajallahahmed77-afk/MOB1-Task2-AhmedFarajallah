package com.example.lemonade;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private static final int SELECT = 0;
    private static final int SQUEEZE = 1;
    private static final int DRINK = 2;
    private static final int RESTART = 3;

    private static final String KEY_STATE = "lemonade_state";
    private static final String KEY_SQUEEZE_COUNT = "squeeze_count";

    private int lemonadeState = SELECT;
    private int squeezeCount = 0;
    private final Random random = new Random();

    private ImageView lemonImage;
    private TextView lemonText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lemonImage = findViewById(R.id.lemon_image);
        lemonText = findViewById(R.id.lemon_text);

        if (savedInstanceState != null) {
            lemonadeState = savedInstanceState.getInt(KEY_STATE, SELECT);
            squeezeCount = savedInstanceState.getInt(KEY_SQUEEZE_COUNT, 0);
        }
        updateScreen();
    }

    public void onLemonClick(View view) {
        switch (lemonadeState) {
            case SELECT:
                lemonadeState = SQUEEZE;
                squeezeCount = random.nextInt(3) + 2;
                break;
            case SQUEEZE:
                squeezeCount--;
                if (squeezeCount <= 0) {
                    lemonadeState = DRINK;
                }
                break;
            case DRINK:
                lemonadeState = RESTART;
                break;
            default:
                lemonadeState = SELECT;
                break;
        }
        updateScreen();
    }

    private void updateScreen() {
        int imageRes;
        int textRes;
        int descriptionRes;

        switch (lemonadeState) {
            case SELECT:
                imageRes = R.drawable.lemon_tree;
                textRes = R.string.lemon_select;
                descriptionRes = R.string.lemon_tree_content_description;
                break;
            case SQUEEZE:
                imageRes = R.drawable.lemon_squeeze;
                textRes = R.string.lemon_squeeze;
                descriptionRes = R.string.lemon_content_description;
                break;
            case DRINK:
                imageRes = R.drawable.lemon_drink;
                textRes = R.string.lemon_drink;
                descriptionRes = R.string.glass_of_lemonade_content_description;
                break;
            default:
                imageRes = R.drawable.lemon_restart;
                textRes = R.string.lemon_empty_glass;
                descriptionRes = R.string.empty_glass_content_description;
                break;
        }

        lemonImage.setImageResource(imageRes);
        lemonImage.setContentDescription(getString(descriptionRes));
        lemonText.setText(textRes);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_STATE, lemonadeState);
        outState.putInt(KEY_SQUEEZE_COUNT, squeezeCount);
    }
}
