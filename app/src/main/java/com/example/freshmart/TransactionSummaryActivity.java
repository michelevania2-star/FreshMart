package com.example.freshmart;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import java.util.Locale;

public class TransactionSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_summary);

        TextView tvSummaryDetails = findViewById(R.id.tvSummaryDetails);
        TextView tvTotalPrice = findViewById(R.id.tvTotalPrice);
        Button btnBack = findViewById(R.id.btnBackToMenu);

        @SuppressWarnings("unchecked")
        List<Product> purchasedItems = (List<Product>) getIntent().getSerializableExtra("PURCHASED_ITEMS");

        StringBuilder summaryBuilder = new StringBuilder();
        double grandTotal = 0.0;

        if (purchasedItems != null) {
            for (Product item : purchasedItems) {
                double subtotal = item.getSubtotal();
                grandTotal += subtotal;

                summaryBuilder.append(String.format(Locale.US,
                        "• %s\n   Qty: %d x $%.2f  |  Subtotal: $%.2f\n\n",
                        item.getName(),
                        item.getSelectedQuantity(),
                        item.getPrice(),
                        subtotal));
            }
        }

        tvSummaryDetails.setText(summaryBuilder.toString());
        tvTotalPrice.setText(String.format(Locale.US, "Total Price: $%.2f", grandTotal));

        btnBack.setOnClickListener(v -> finish());
    }
}