package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

import java.util.Random;

// يوسف مهدي - 1320235804
public class MainActivity extends AppCompatActivity {

    private static final String KEY_STEP = "current_step";
    private static final String KEY_SQUEEZE_COUNT = "squeeze_count";

    private static final int STEP_TREE = 1;
    private static final int STEP_SQUEEZE = 2;
    private static final int STEP_DRINK = 3;
    private static final int STEP_RESTART = 4;

    private MaterialCardView mCardLemon;
    private ImageView mImageLemonStage;
    private TextView mTextInstruction;

    private final Random mRandom = new Random();
    private int mCurrentStep = STEP_TREE;
    private int mSqueezeRemaining = 0;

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

        mCardLemon = findViewById(R.id.card_lemon);
        mImageLemonStage = findViewById(R.id.image_lemon_stage);
        mTextInstruction = findViewById(R.id.text_instruction);

        // حفظ المرحلة لو لفت الشاشة
        if (savedInstanceState != null) {
            mCurrentStep = savedInstanceState.getInt(KEY_STEP, STEP_TREE);
            mSqueezeRemaining = savedInstanceState.getInt(KEY_SQUEEZE_COUNT, 0);
        }

        updateStageUI();

        mCardLemon.setOnClickListener(v -> handleLemonTap());
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_STEP, mCurrentStep);
        outState.putInt(KEY_SQUEEZE_COUNT, mSqueezeRemaining);
    }

    private void handleLemonTap() {
        switch (mCurrentStep) {
            case STEP_TREE:
                // عدد عشوائي للعصر بين 2 و 4
                mCurrentStep = STEP_SQUEEZE;
                mSqueezeRemaining = mRandom.nextInt(3) + 2;
                break;

            case STEP_SQUEEZE:
                mSqueezeRemaining--;
                if (mSqueezeRemaining <= 0) {
                    mCurrentStep = STEP_DRINK;
                } else {
                    Toast.makeText(
                            this,
                            getString(R.string.squeeze_progress, mSqueezeRemaining),
                            Toast.LENGTH_SHORT
                    ).show();
                }
                break;

            case STEP_DRINK:
                mCurrentStep = STEP_RESTART;
                break;

            case STEP_RESTART:
            default:
                mCurrentStep = STEP_TREE;
                break;
        }
        updateStageUI();
    }

    private void updateStageUI() {
        int imageRes;
        int labelRes;

        switch (mCurrentStep) {
            case STEP_TREE:
                imageRes = R.drawable.lemon_tree;
                labelRes = R.string.step_tree_label;
                break;
            case STEP_SQUEEZE:
                imageRes = R.drawable.lemon_squeeze;
                labelRes = R.string.step_squeeze_label;
                break;
            case STEP_DRINK:
                imageRes = R.drawable.lemon_drink;
                labelRes = R.string.step_drink_label;
                break;
            case STEP_RESTART:
            default:
                imageRes = R.drawable.lemon_restart;
                labelRes = R.string.step_restart_label;
                break;
        }

        mImageLemonStage.setImageResource(imageRes);
        mImageLemonStage.setContentDescription(getString(labelRes));
        mTextInstruction.setText(labelRes);
    }
}
