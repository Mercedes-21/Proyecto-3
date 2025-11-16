package com.example.cosmeticos_mercy;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.example.cosmeticos_mercy.adapters.SaleItemAdapter;
import com.example.cosmeticos_mercy.database.DatabaseHelper;
import com.example.cosmeticos_mercy.models.Product;
import com.example.cosmeticos_mercy.models.Sale;
import com.example.cosmeticos_mercy.models.SaleItem;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AddSaleActivity extends AppCompatActivity implements SaleItemAdapter.OnItemChangeListener {

    private EditText editTextCustomerName, editTextNotes;
    private RecyclerView recyclerViewProducts;
    private TextView textViewTotal;
    private Button buttonSave;
    private DatabaseHelper databaseHelper;
    private SaleItemAdapter adapter;
    private List<Product> productList;
    private List<SaleItem> saleItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_sale);

        databaseHelper = new DatabaseHelper(this);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Nueva Venta");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Vincular elementos del layout
        editTextCustomerName = findViewById(R.id.editTextCustomerName);
        editTextNotes = findViewById(R.id.editTextNotes);
        recyclerViewProducts = findViewById(R.id.recyclerViewProducts);
        textViewTotal = findViewById(R.id.textViewTotal);
        buttonSave = findViewById(R.id.buttonSaveSale);

        // Configurar RecyclerView
        recyclerViewProducts.setLayoutManager(new LinearLayoutManager(this));
        saleItems = new ArrayList<>();
        productList = databaseHelper.getAllProducts();

        if (productList.isEmpty()) {
            Toast.makeText(this, "No hay productos disponibles. Agrega productos primero.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Inicializar items de venta con productos disponibles
        for (Product product : productList) {
            if (product.getStock() > 0) {
                SaleItem item = new SaleItem(0, product.getId(), product.getName(), 0, product.getPrice());
                saleItems.add(item);
            }
        }

        adapter = new SaleItemAdapter(this, saleItems, this);
        recyclerViewProducts.setAdapter(adapter);

        updateTotal();

        buttonSave.setOnClickListener(v -> saveSale());
    }

    private void saveSale() {
        String customerName = editTextCustomerName.getText().toString().trim();
        String notes = editTextNotes.getText().toString().trim();

        // Validar
        if (customerName.isEmpty()) {
            editTextCustomerName.setError("Ingresa el nombre del cliente");
            editTextCustomerName.requestFocus();
            return;
        }

        // Filtrar solo items con cantidad > 0
        List<SaleItem> itemsToSave = new ArrayList<>();
        for (SaleItem item : saleItems) {
            if (item.getQuantity() > 0) {
                itemsToSave.add(item);
            }
        }

        if (itemsToSave.isEmpty()) {
            Toast.makeText(this, "Agrega al menos un producto a la venta", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validar stock
        for (SaleItem item : itemsToSave) {
            Product product = databaseHelper.getProduct(item.getProductId());
            if (product.getStock() < item.getQuantity()) {
                Toast.makeText(this, "Stock insuficiente para: " + item.getProductName(), Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // Calcular total
        double total = 0;
        for (SaleItem item : itemsToSave) {
            total += item.getSubtotal();
        }

        // Obtener fecha actual
        String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

        // Crear venta
        Sale sale = new Sale(customerName, currentDate, total, notes);
        long result = databaseHelper.addSale(sale, itemsToSave);

        if (result != -1) {
            Toast.makeText(this, "Venta registrada exitosamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al registrar venta", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onItemChanged() {
        updateTotal();
    }

    private void updateTotal() {
        double total = 0;
        for (SaleItem item : saleItems) {
            total += item.getSubtotal();
        }
        textViewTotal.setText(String.format(Locale.getDefault(), "Total: $%.2f", total));
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}

