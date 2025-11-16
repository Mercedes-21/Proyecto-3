package com.example.cosmeticos_mercy;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.example.cosmeticos_mercy.adapters.SaleAdapter;
import com.example.cosmeticos_mercy.database.DatabaseHelper;
import com.example.cosmeticos_mercy.models.Sale;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class SalesActivity extends AppCompatActivity implements SaleAdapter.OnSaleDeleteListener {

    private RecyclerView recyclerView;
    private SaleAdapter saleAdapter;
    private DatabaseHelper databaseHelper;
    private List<Sale> saleList;
    private TextView textViewEmpty;
    private EditText editTextSearch;
    private FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sales);

        // Configurar botón de retroceso en la barra de acción
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Ventas");
        }

        databaseHelper = new DatabaseHelper(this);

        // Vincular elementos del layout
        recyclerView = findViewById(R.id.recyclerViewSales);
        textViewEmpty = findViewById(R.id.textViewEmpty);
        editTextSearch = findViewById(R.id.editTextSearch);
        fabAdd = findViewById(R.id.fabAddSale);

        // Configurar RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        // Cargar ventas
        loadSales();

        // Botón para agregar nueva venta
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(SalesActivity.this, AddSaleActivity.class);
            startActivity(intent);
        });

        // Búsqueda de ventas
        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchSales(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void loadSales() {
        saleList = databaseHelper.getAllSales();

        if (saleList.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            textViewEmpty.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            textViewEmpty.setVisibility(View.GONE);
            saleAdapter = new SaleAdapter(this, saleList, this);
            recyclerView.setAdapter(saleAdapter);
        }
    }

    private void searchSales(String keyword) {
        if (keyword.isEmpty()) {
            loadSales();
        } else {
            List<Sale> filteredList = databaseHelper.searchSales(keyword);
            if (saleAdapter != null) {
                saleAdapter.updateList(filteredList);
            }

            if (filteredList.isEmpty()) {
                recyclerView.setVisibility(View.GONE);
                textViewEmpty.setVisibility(View.VISIBLE);
                textViewEmpty.setText("No se encontraron ventas");
            } else {
                recyclerView.setVisibility(View.VISIBLE);
                textViewEmpty.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void onSaleDeleted() {
        loadSales();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSales();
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

