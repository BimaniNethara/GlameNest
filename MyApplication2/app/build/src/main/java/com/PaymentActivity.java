package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;  // Import View needed
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends AppCompatActivity {

    private ImageView ivBack;
    private RadioButton rbAxis, rbHDFC;
    private Button btnProceedToPay;
    private Button btnOffers;
    private Button btnAddNewCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Change 'activity_main' to your actual payment layout file name
        setContentView(R.layout.activity_payement);

        ivBack = findViewById(R.id.ivBack);
        rbAxis = findViewById(R.id.rbAxis);
        rbHDFC = findViewById(R.id.rbHDFC);
        btnProceedToPay = findViewById(R.id.btnProceedToPay);
        btnAddNewCard = findViewById(R.id.btnAddNewCard);
        btnOffers = findViewById(R.id.btnOffers);

        // Back button finishes activity
        ivBack.setOnClickListener(v -> finish());

        // Radio button exclusive selection
        rbAxis.setOnClickListener(v -> {
            rbAxis.setChecked(true);
            rbHDFC.setChecked(false);
        });

        rbHDFC.setOnClickListener(v -> {
            rbHDFC.setChecked(true);
            rbAxis.setChecked(false);
        });

        btnProceedToPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (rbAxis.isChecked()) {
                    Toast.makeText(PaymentActivity.this, "Paying with Axis Bank card", Toast.LENGTH_SHORT).show();

                    // Navigate to PaymentDetailsActivity after a brief delay (to show the toast)
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            Intent intent = new Intent(PaymentActivity.this, PaymentDetails.class);
                            startActivity(intent);
                        }
                    }, Toast.LENGTH_SHORT);

                } else if (rbHDFC.isChecked()) {
                    Toast.makeText(PaymentActivity.this, "Paying with HDFC Bank card", Toast.LENGTH_SHORT).show();

                    // Navigate to PaymentDetailsActivity after a brief delay
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            Intent intent = new Intent(PaymentActivity.this, PaymentDetails.class);
                            startActivity(intent);
                        }
                    }, Toast.LENGTH_SHORT);

                } else {
                    Toast.makeText(PaymentActivity.this, "Please select a card", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Add new card button click
        btnAddNewCard.setOnClickListener(v -> {
            Intent intent = new Intent(PaymentActivity.this, PaymentActivity2.class);
            startActivity(intent);
        });

        // Offers button click
        btnOffers.setOnClickListener(v -> {
            Intent intent = new Intent(PaymentActivity.this, MyOffers.class);
            startActivity(intent);
        });
    }
}
