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
import com.example.cosmeticos_mercy.AddEditProductActivity;
import com.example.cosmeticos_mercy.R;
import com.example.cosmeticos_mercy.database.DatabaseHelper;
import com.example.cosmeticos_mercy.models.Product;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private Context context;
    private List<Product> productList;
    private DatabaseHelper databaseHelper;
    private OnProductDeleteListener deleteListener;

    public interface OnProductDeleteListener {
        void onProductDeleted();
    }

    public ProductAdapter(Context context, List<Product> productList, OnProductDeleteListener listener) {
        this.context = context;
        this.productList = productList;
        this.databaseHelper = new DatabaseHelper(context);
        this.deleteListener = listener;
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

        holder.textViewName.setText(product.getName());
        holder.textViewDescription.setText(product.getDescription());
        holder.textViewPrice.setText(String.format(Locale.getDefault(), "$%.2f", product.getPrice()));
        holder.textViewStock.setText("Stock: " + product.getStock());

        // Botón Editar
        holder.buttonEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddEditProductActivity.class);
            intent.putExtra("PRODUCT_ID", product.getId());
            intent.putExtra("IS_EDIT", true);
            context.startActivity(intent);
        });

        // Botón Eliminar
        holder.buttonDelete.setOnClickListener(v -> {
            showDeleteConfirmationDialog(product);
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    private void showDeleteConfirmationDialog(Product product) {
        new AlertDialog.Builder(context)
                .setTitle("Eliminar Producto")
                .setMessage("¿Estás seguro de eliminar " + product.getName() + "?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    databaseHelper.deleteProduct(product.getId());
                    Toast.makeText(context, "Producto eliminado", Toast.LENGTH_SHORT).show();
                    if (deleteListener != null) {
                        deleteListener.onProductDeleted();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    public void updateList(List<Product> newList) {
        this.productList = newList;
        notifyDataSetChanged();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView textViewName, textViewDescription, textViewPrice, textViewStock;
        Button buttonEdit, buttonDelete;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewName = itemView.findViewById(R.id.textViewProductName);
            textViewDescription = itemView.findViewById(R.id.textViewProductDescription);
            textViewPrice = itemView.findViewById(R.id.textViewProductPrice);
            textViewStock = itemView.findViewById(R.id.textViewProductStock);
            buttonEdit = itemView.findViewById(R.id.buttonEdit);
            buttonDelete = itemView.findViewById(R.id.buttonDelete);
        }
    }
}

