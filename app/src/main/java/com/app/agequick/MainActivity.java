package com.app.agequick;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBirthYear, editTextCurrentYear;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textAgeQuickResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBirthYear = findViewById(R.id.editTextBirthYear);
        editTextCurrentYear = findViewById(R.id.editTextCurrentYear);
        btnCalculate = findViewById(R.id.btnCalculateAge);
        btnCopy = findViewById(R.id.btnCopyAge);
        btnShare = findViewById(R.id.btnShareAge);
        btnReset = findViewById(R.id.btnResetAge);
        resultCard = findViewById(R.id.resultCardAgeQuick);
        textAgeQuickResult = findViewById(R.id.textAgeQuickResult);

        resultCard.setVisibility(View.VISIBLE);
        textAgeQuickResult.setText("Age will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAge();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateAge() {
        String birthYearStr = editTextBirthYear.getText().toString().trim();
        String currentYearStr = editTextCurrentYear.getText().toString().trim();

        if (birthYearStr.isEmpty() || currentYearStr.isEmpty()) {
            Toast.makeText(this, "Enter both years.", Toast.LENGTH_SHORT).show();
            return;
        }

        int birthYear, currentYear;
        try {
            birthYear = Integer.parseInt(birthYearStr.replaceAll("[^0-9]", ""));
            currentYear = Integer.parseInt(currentYearStr.replaceAll("[^0-9]", ""));
            if (currentYear < birthYear) throw new IllegalArgumentException();
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid years (current ≥ birth year).", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = currentYear - birthYear;
        resultText = String.format("Age: %d", age);

        textAgeQuickResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("AgeQuick Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextBirthYear.setText("");
        editTextCurrentYear.setText("");
        resultText = "";
        textAgeQuickResult.setText("Age will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}