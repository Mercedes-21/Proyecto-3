package com.example.cosmeticos_mercy.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.cosmeticos_mercy.R;
import com.example.cosmeticos_mercy.models.SaleItem;
import java.util.List;
import java.util.Locale;

public class SaleItemDetailAdapter extends RecyclerView.Adapter<SaleItemDetailAdapter.SaleItemViewHolder> {

    private Context context;
    private List<SaleItem> items;

    public SaleItemDetailAdapter(Context context, List<SaleItem> items) {
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public SaleItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_sale_detail, parent, false);
        return new SaleItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SaleItemViewHolder holder, int position) {
        SaleItem item = items.get(position);

        holder.textViewProductName.setText(item.getProductName());
        holder.textViewQuantity.setText("Cantidad: " + item.getQuantity());
        holder.textViewPrice.setText(String.format(Locale.getDefault(), "Precio: $%.2f", item.getPrice()));
        holder.textViewSubtotal.setText(String.format(Locale.getDefault(), "Subtotal: $%.2f", item.getSubtotal()));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class SaleItemViewHolder extends RecyclerView.ViewHolder {
        TextView textViewProductName, textViewQuantity, textViewPrice, textViewSubtotal;

        public SaleItemViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewProductName = itemView.findViewById(R.id.textViewProductName);
            textViewQuantity = itemView.findViewById(R.id.textViewQuantity);
            textViewPrice = itemView.findViewById(R.id.textViewPrice);
            textViewSubtotal = itemView.findViewById(R.id.textViewSubtotal);
        }
    }
}

