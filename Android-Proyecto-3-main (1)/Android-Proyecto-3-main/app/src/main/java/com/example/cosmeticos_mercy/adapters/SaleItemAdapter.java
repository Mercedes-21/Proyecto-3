package com.example.cosmeticos_mercy.adapters;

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
import com.example.cosmeticos_mercy.R;
import com.example.cosmeticos_mercy.models.SaleItem;
import java.util.List;
import java.util.Locale;

public class SaleItemAdapter extends RecyclerView.Adapter<SaleItemAdapter.SaleItemViewHolder> {

    private Context context;
    private List<SaleItem> items;
    private OnItemChangeListener listener;

    public interface OnItemChangeListener {
        void onItemChanged();
    }

    public SaleItemAdapter(Context context, List<SaleItem> items, OnItemChangeListener listener) {
        this.context = context;
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SaleItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_sale_product, parent, false);
        return new SaleItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SaleItemViewHolder holder, int position) {
        SaleItem item = items.get(position);

        holder.textViewProductName.setText(item.getProductName());
        holder.textViewPrice.setText(String.format(Locale.getDefault(), "$%.2f", item.getPrice()));
        holder.editTextQuantity.setText(item.getQuantity() > 0 ? String.valueOf(item.getQuantity()) : "");
        holder.textViewSubtotal.setText(String.format(Locale.getDefault(), "$%.2f", item.getSubtotal()));

        // Remover listener anterior si existe
        if (holder.textWatcher != null) {
            holder.editTextQuantity.removeTextChangedListener(holder.textWatcher);
        }

        // Crear nuevo TextWatcher
        holder.textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    int quantity = s.toString().isEmpty() ? 0 : Integer.parseInt(s.toString());
                    item.setQuantity(quantity);
                    holder.textViewSubtotal.setText(String.format(Locale.getDefault(), "$%.2f", item.getSubtotal()));
                    if (listener != null) {
                        listener.onItemChanged();
                    }
                } catch (NumberFormatException e) {
                    item.setQuantity(0);
                    holder.textViewSubtotal.setText("$0.00");
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        holder.editTextQuantity.addTextChangedListener(holder.textWatcher);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class SaleItemViewHolder extends RecyclerView.ViewHolder {
        TextView textViewProductName, textViewPrice, textViewSubtotal;
        EditText editTextQuantity;
        TextWatcher textWatcher;

        public SaleItemViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewProductName = itemView.findViewById(R.id.textViewProductName);
            textViewPrice = itemView.findViewById(R.id.textViewPrice);
            editTextQuantity = itemView.findViewById(R.id.editTextQuantity);
            textViewSubtotal = itemView.findViewById(R.id.textViewSubtotal);
        }
    }
}

