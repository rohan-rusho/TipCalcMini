package com.appjiutt.tipcalcmini;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBill, editTextTipPercent;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBill = findViewById(R.id.editTextBill);
        editTextTipPercent = findViewById(R.id.editTextTipPercent);
        btnCalculate = findViewById(R.id.btnCalculateTip);
        btnCopy = findViewById(R.id.btnCopyTipCalc);
        btnShare = findViewById(R.id.btnShareTipCalc);
        btnReset = findViewById(R.id.btnResetTipCalc);
        resultCard = findViewById(R.id.resultCardTipCalcMini);
        textResult = findViewById(R.id.textTipCalcResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateTip());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateTip() {
        String billStr = editTextBill.getText().toString().trim();
        String tipStr = editTextTipPercent.getText().toString().trim();

        if (billStr.isEmpty() || tipStr.isEmpty()) {
            Toast.makeText(this, "Enter bill and tip percentage.", Toast.LENGTH_SHORT).show();
            return;
        }

        double bill, tipPercent;
        try {
            bill = Double.parseDouble(billStr.replaceAll("[^0-9.\\-]", ""));
            tipPercent = Double.parseDouble(tipStr.replaceAll("[^0-9.\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (bill < 0) {
            Toast.makeText(this, "Bill amount must be non-negative.", Toast.LENGTH_SHORT).show();
            return;
        }

        double tipAmount = bill * tipPercent / 100.0;
        double totalAmount = bill + tipAmount;
        DecimalFormat df = new DecimalFormat("#.######");

        resultText = "Tip amount = " + df.format(tipAmount) + "\nTotal = " + df.format(totalAmount);
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TipCalcMini Result", resultText);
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
        editTextBill.setText("");
        editTextTipPercent.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}