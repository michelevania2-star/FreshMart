package com.example.freshmart;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private Context context;
    private List<Product> productList;

    public ProductAdapter(Context context, List<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.tvName.setText(product.getName());
        holder.tvStock.setText("Available Quantity: " + product.getStock());
        holder.tvPrice.setText(String.format(Locale.US, "Price: $%.2f", product.getPrice()));

        holder.etQuantity.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String input = s.toString().trim();
                if (input.isEmpty()) {
                    product.setSelectedQuantity(0);
                    holder.etQuantity.setError(null);
                } else {
                    int qty = Integer.parseInt(input);
                    product.setSelectedQuantity(qty);
                    if (qty > product.getStock()) {
                        holder.etQuantity.setError("Exceeds available stock (" + product.getStock() + ")");
                    } else {
                        holder.etQuantity.setError(null);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvStock, tvPrice;
        EditText etQuantity;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvProductName);
            tvStock = itemView.findViewById(R.id.tvProductStock);
            tvPrice = itemView.findViewById(R.id.tvProductPrice);
            etQuantity = itemView.findViewById(R.id.etBuyQuantity);
        }
    }
}