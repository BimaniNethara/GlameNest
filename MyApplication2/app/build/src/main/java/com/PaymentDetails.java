package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PaymentDetails extends AppCompatActivity {
    private TextView tvDate, tvPaymentMethod, tvCardNumber, tvCardholderName, tvEmail, tvAmount;
    private Button btnCancel, btnProceed;
    

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_payment_details);
        tvDate = findViewById(R.id.tvDate);
        tvPaymentMethod = findViewById(R.id.tvPaymentMethod);
        tvCardNumber = findViewById(R.id.tvCardNumber);
        tvCardholderName = findViewById(R.id.tvCardholderName);
        tvEmail = findViewById(R.id.tvEmail);
        tvAmount = findViewById(R.id.tvAmount);



        btnCancel = findViewById(R.id.btnCancel);
        btnProceed = findViewById(R.id.btnProceed);

        // Set sample data or get from intent extras
        setOrderDetails();

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to navigate to the PaymentActivity
                Intent intent = new Intent(PaymentDetails.this, PaymentActivity.class);

                // Optionally, you can add flags or extras to the intent if needed
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); // Clears previous activities in the stack

                startActivity(intent);
                finish(); // Finishes the current activity to prevent it from being in the back stack
            }
        });

        btnProceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Proceed with payment process
                Toast.makeText(PaymentDetails.this, "Order payment confirmed! Thank you for your purchase.", Toast.LENGTH_LONG).show();

                startActivity(new Intent(PaymentDetails.this, MainActivity.class));

            }
        });
    }




    private void setOrderDetails() {
        // Ideally, you get these from the previous screen via Intent extras
        tvDate.setText("Date: 07-13-2025");
        tvPaymentMethod.setText("Payment Method: VISA");
        tvCardNumber.setText("Card Number: ** ** 8888");
        tvCardholderName.setText("Cardholder Name: ABC Perera");
        tvEmail.setText("Email: 123@gmail.com");
        tvAmount.setText("Total Amount: Rs 6000");
    }
}


