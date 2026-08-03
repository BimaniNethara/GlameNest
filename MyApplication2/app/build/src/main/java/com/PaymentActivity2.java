package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class PaymentActivity2 extends AppCompatActivity {

    private Spinner spinnerMonth, spinnerYear;
    private EditText etCardNumber, etCVV, etCardHolderName;
    private Button btnSaveCard;
    private ImageView btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment2);

        spinnerMonth = findViewById(R.id.spinnerMonth);
        spinnerYear = findViewById(R.id.spinnerYear);
        etCardNumber = findViewById(R.id.etCardNumber);
        etCVV = findViewById(R.id.etCVV);
        etCardHolderName = findViewById(R.id.etCardHolderName);
        btnSaveCard = findViewById(R.id.btnBackToHome);
        btnClose = findViewById(R.id.btnClose);

        setupMonthSpinner();
        setupYearSpinner();

        btnSaveCard.setOnClickListener(v -> saveCardDetails());
        btnClose.setOnClickListener(v -> finish());
    }

    private void setupMonthSpinner() {
        List<String> months = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            months.add(String.format("%02d", i));
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, months);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMonth.setAdapter(adapter);
    }

    private void setupYearSpinner() {
        List<String> years = new ArrayList<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = 0; i < 10; i++) {
            years.add(String.valueOf(currentYear + i));
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, years);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerYear.setAdapter(adapter);
    }

    private void saveCardDetails() {
        String cardNumber = etCardNumber.getText().toString().trim();
        String cvv = etCVV.getText().toString().trim();
        String cardHolderName = etCardHolderName.getText().toString().trim();

        if (cardNumber.isEmpty() || cvv.isEmpty() || cardHolderName.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            navigateToUnsuccess();
        } else if (cardNumber.length() != 12) {
            Toast.makeText(this, "Card number must be 12 digits", Toast.LENGTH_SHORT).show();
            navigateToUnsuccess();
        } else if (cvv.length() != 3) {
            Toast.makeText(this, "CVV must be exactly 3 digits", Toast.LENGTH_SHORT).show();
            navigateToUnsuccess();
        } else {
            navigateToSuccess();
        }
    }

    private void navigateToSuccess() {
        Intent intent = new Intent(PaymentActivity2.this, successful.class);
        startActivity(intent);
    }

    private void navigateToUnsuccess() {
        Intent intent = new Intent(PaymentActivity2.this, NotSuccess.class);
        startActivity(intent);
    }
}
