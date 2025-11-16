package com.example.cosmeticos_mercy;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.TextView;
import com.example.cosmeticos_mercy.adapters.SaleItemDetailAdapter;
import com.example.cosmeticos_mercy.database.DatabaseHelper;
import com.example.cosmeticos_mercy.models.Sale;
import com.example.cosmeticos_mercy.models.SaleItem;
import java.util.List;
import java.util.Locale;

public class SaleDetailActivity extends AppCompatActivity {

    private TextView textViewCustomer, textViewDate, textViewTotal, textViewNotes;
    private RecyclerView recyclerViewItems;
    private DatabaseHelper databaseHelper;
    private int saleId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sale_detail);

        databaseHelper = new DatabaseHelper(this);
        saleId = getIntent().getIntExtra("SALE_ID", -1);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Detalle de Venta");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Vincular elementos
        textViewCustomer = findViewById(R.id.textViewCustomer);
        textViewDate = findViewById(R.id.textViewDate);
        textViewTotal = findViewById(R.id.textViewTotal);
        textViewNotes = findViewById(R.id.textViewNotes);
        recyclerViewItems = findViewById(R.id.recyclerViewItems);

        // Configurar RecyclerView
        recyclerViewItems.setLayoutManager(new LinearLayoutManager(this));

        loadSaleDetails();
    }

    private void loadSaleDetails() {
        Sale sale = databaseHelper.getSale(saleId);
        if (sale != null) {
            textViewCustomer.setText("Cliente: " + sale.getCustomerName());
            textViewDate.setText("Fecha: " + sale.getDate());
            textViewTotal.setText(String.format(Locale.getDefault(), "Total: $%.2f", sale.getTotal()));

            if (sale.getNotes() != null && !sale.getNotes().isEmpty()) {
                textViewNotes.setText("Notas: " + sale.getNotes());
            } else {
                textViewNotes.setText("Notas: N/A");
            }

            // Cargar items
            List<SaleItem> items = databaseHelper.getSaleItems(saleId);
            SaleItemDetailAdapter adapter = new SaleItemDetailAdapter(this, items);
            recyclerViewItems.setAdapter(adapter);
        }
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

