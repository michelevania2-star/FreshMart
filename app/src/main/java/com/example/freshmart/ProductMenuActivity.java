package com.example.freshmart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ProductMenuActivity extends AppCompatActivity {

    private RecyclerView rvProducts;
    private Button btnCheckout;
    private DatabaseHelper dbHelper;
    private List<Product> productList;
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_menu);

        dbHelper = new DatabaseHelper(this);
        rvProducts = findViewById(R.id.rvProducts);
        btnCheckout = findViewById(R.id.btnCheckout);

        rvProducts.setLayoutManager(new LinearLayoutManager(this));
        loadProducts();

        btnCheckout.setOnClickListener(v -> processCheckout());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts(); // Refresh stock when returning from summary
    }

    private void loadProducts() {
        productList = dbHelper.getAllProducts();
        adapter = new ProductAdapter(this, productList);
        rvProducts.setAdapter(adapter);
    }

    private void processCheckout() {
        List<Product> purchasedItems = new ArrayList<>();

        for (Product product : productList) {
            int qty = product.getSelectedQuantity();

            // Validation: Cannot buy more than available stock
            if (qty > product.getStock()) {
                Toast.makeText(this,
                        "Cannot buy " + qty + " " + product.getName() + "(s) when only " + product.getStock() + " available!",
                        Toast.LENGTH_LONG).show();
                return;
            }

            if (qty > 0) {
                purchasedItems.add(product);
            }
        }

        if (purchasedItems.isEmpty()) {
            Toast.makeText(this, "Please select at least 1 product to buy.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Deduct stock in SQLite Database
        for (Product item : purchasedItems) {
            int remainingStock = item.getStock() - item.getSelectedQuantity();
            dbHelper.updateProductStock(item.getId(), remainingStock);
        }

        // Navigate to Transaction Summary
        Intent intent = new Intent(ProductMenuActivity.this, TransactionSummaryActivity.class);
        intent.putExtra("PURCHASED_ITEMS", (Serializable) purchasedItems);
        startActivity(intent);
    }
}