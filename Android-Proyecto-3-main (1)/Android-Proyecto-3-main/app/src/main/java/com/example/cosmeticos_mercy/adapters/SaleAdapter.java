package com.example.cosmeticos_mercy.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.cosmeticos_mercy.R;
import com.example.cosmeticos_mercy.SaleDetailActivity;
import com.example.cosmeticos_mercy.database.DatabaseHelper;
import com.example.cosmeticos_mercy.models.Sale;
import java.util.List;
import java.util.Locale;

public class SaleAdapter extends RecyclerView.Adapter<SaleAdapter.SaleViewHolder> {

    private Context context;
    private List<Sale> saleList;
    private DatabaseHelper databaseHelper;
    private OnSaleDeleteListener deleteListener;

    public interface OnSaleDeleteListener {
        void onSaleDeleted();
    }

    public SaleAdapter(Context context, List<Sale> saleList, OnSaleDeleteListener listener) {
        this.context = context;
        this.saleList = saleList;
        this.databaseHelper = new DatabaseHelper(context);
        this.deleteListener = listener;
    }

    @NonNull
    @Override
    public SaleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_sale, parent, false);
        return new SaleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SaleViewHolder holder, int position) {
        Sale sale = saleList.get(position);

        holder.textViewCustomer.setText("Cliente: " + sale.getCustomerName());
        holder.textViewDate.setText("Fecha: " + sale.getDate());
        holder.textViewTotal.setText(String.format(Locale.getDefault(), "Total: $%.2f", sale.getTotal()));

        // Botón Ver Detalles
        holder.buttonDetails.setOnClickListener(v -> {
            Intent intent = new Intent(context, SaleDetailActivity.class);
            intent.putExtra("SALE_ID", sale.getId());
            context.startActivity(intent);
        });

        // Botón Eliminar
        holder.buttonDelete.setOnClickListener(v -> {
            showDeleteConfirmationDialog(sale);
        });
    }

    @Override
    public int getItemCount() {
        return saleList.size();
    }

    private void showDeleteConfirmationDialog(Sale sale) {
        new AlertDialog.Builder(context)
                .setTitle("Eliminar Venta")
                .setMessage("¿Estás seguro de eliminar esta venta?\nEsto restaurará el stock de los productos.")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    databaseHelper.deleteSale(sale.getId());
                    Toast.makeText(context, "Venta eliminada", Toast.LENGTH_SHORT).show();
                    if (deleteListener != null) {
                        deleteListener.onSaleDeleted();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    public void updateList(List<Sale> newList) {
        this.saleList = newList;
        notifyDataSetChanged();
    }

    static class SaleViewHolder extends RecyclerView.ViewHolder {
        TextView textViewCustomer, textViewDate, textViewTotal;
        Button buttonDetails, buttonDelete;

        public SaleViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewCustomer = itemView.findViewById(R.id.textViewCustomer);
            textViewDate = itemView.findViewById(R.id.textViewDate);
            textViewTotal = itemView.findViewById(R.id.textViewTotal);
            buttonDetails = itemView.findViewById(R.id.buttonDetails);
            buttonDelete = itemView.findViewById(R.id.buttonDelete);
        }
    }
}

