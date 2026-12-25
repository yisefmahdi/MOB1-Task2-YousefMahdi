package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;
import java.util.Locale;

// يوسف زياد مهدي (1320235804)
public class MainActivity extends AppCompatActivity {

    private TextInputEditText mEditBillAmount;
    private TextInputEditText mEditTipPercent;
    private MaterialSwitch mSwitchRoundUp;
    private TextView mTextTipResult;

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

        mEditBillAmount = findViewById(R.id.edit_bill_amount);
        mEditTipPercent = findViewById(R.id.edit_tip_percent);
        mSwitchRoundUp = findViewById(R.id.switch_round_up);
        mTextTipResult = findViewById(R.id.text_tip_result);

        // يحسب تلقائي كل ما نكتب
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

        mEditBillAmount.addTextChangedListener(watcher);
        mEditTipPercent.addTextChangedListener(watcher);

        mSwitchRoundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {
        double amount = parseDoubleSafely(mEditBillAmount.getText());
        double tipPercent = parseDoubleSafely(mEditTipPercent.getText());

        double tip = (tipPercent / 100.0) * amount;

        // تقريب لفوق لو السويتش شغال
        if (mSwitchRoundUp.isChecked()) {
            tip = Math.ceil(tip);
        }

        String formattedTip = NumberFormat.getCurrencyInstance(Locale.US).format(tip);
        mTextTipResult.setText(getString(R.string.tip_amount, formattedTip));
    }

    // عشان ما يطلع خطا لو الخانة فاضية
    private double parseDoubleSafely(Editable text) {
        if (text == null) return 0.0;
        String value = text.toString().trim();
        if (value.isEmpty()) return 0.0;
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
