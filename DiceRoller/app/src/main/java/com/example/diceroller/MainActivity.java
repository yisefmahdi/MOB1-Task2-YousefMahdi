package com.example.diceroller;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.util.Random;

// يوسف مهدي - 1320235804
public class MainActivity extends AppCompatActivity {

    private static final String KEY_DICE_VALUE = "dice_value";

    private ImageView mImageDice;
    private MaterialButton mButtonRoll;

    private final Random mRandom = new Random();
    private int mCurrentDice = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mImageDice = findViewById(R.id.image_dice);
        mButtonRoll = findViewById(R.id.button_roll);

        // اذا لفت الشاشة يرجع نفس الرقم
        if (savedInstanceState != null) {
            mCurrentDice = savedInstanceState.getInt(KEY_DICE_VALUE, 1);
        }

        updateDiceImage(mCurrentDice);

        mButtonRoll.setOnClickListener(v -> rollDice());
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_DICE_VALUE, mCurrentDice);
    }

    // رقم عشوائي من 1 ل 6
    private void rollDice() {
        mCurrentDice = mRandom.nextInt(6) + 1;
        updateDiceImage(mCurrentDice);
    }

    private void updateDiceImage(int value) {
        int drawableRes;
        switch (value) {
            case 1:
                drawableRes = R.drawable.dice_1;
                break;
            case 2:
                drawableRes = R.drawable.dice_2;
                break;
            case 3:
                drawableRes = R.drawable.dice_3;
                break;
            case 4:
                drawableRes = R.drawable.dice_4;
                break;
            case 5:
                drawableRes = R.drawable.dice_5;
                break;
            default:
                drawableRes = R.drawable.dice_6;
                break;
        }
        mImageDice.setImageResource(drawableRes);
        mImageDice.setContentDescription(getString(R.string.dice_description, value));
    }
}
