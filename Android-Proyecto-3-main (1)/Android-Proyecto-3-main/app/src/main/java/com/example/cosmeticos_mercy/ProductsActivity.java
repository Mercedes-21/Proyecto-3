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
import com.example.cosmeticos_mercy.adapters.ProductAdapter;
import com.example.cosmeticos_mercy.database.DatabaseHelper;
import com.example.cosmeticos_mercy.models.Product;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class ProductsActivity extends AppCompatActivity implements ProductAdapter.OnProductDeleteListener {

    private RecyclerView recyclerView;
    private ProductAdapter productAdapter;
    private DatabaseHelper databaseHelper;
    private List<Product> productList;
    private TextView textViewEmpty;
    private EditText editTextSearch;
    private FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);

        // Configurar botón de retroceso en la barra de acción
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Productos");
        }

        databaseHelper = new DatabaseHelper(this);

        // Vincular elementos del layout
        recyclerView = findViewById(R.id.recyclerViewProducts);
        textViewEmpty = findViewById(R.id.textViewEmpty);
        editTextSearch = findViewById(R.id.editTextSearch);
        fabAdd = findViewById(R.id.fabAddProduct);

        // Configurar RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        // Cargar productos
        loadProducts();

        // Botón para agregar nuevo producto
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(ProductsActivity.this, AddEditProductActivity.class);
            intent.putExtra("IS_EDIT", false);
            startActivity(intent);
        });

        // Búsqueda de productos
        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchProducts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void loadProducts() {
        productList = databaseHelper.getAllProducts();

        if (productList.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            textViewEmpty.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            textViewEmpty.setVisibility(View.GONE);
            productAdapter = new ProductAdapter(this, productList, this);
            recyclerView.setAdapter(productAdapter);
        }
    }

    private void searchProducts(String keyword) {
        if (keyword.isEmpty()) {
            loadProducts();
        } else {
            List<Product> filteredList = databaseHelper.searchProducts(keyword);
            if (productAdapter != null) {
                productAdapter.updateList(filteredList);
            }

            if (filteredList.isEmpty()) {
                recyclerView.setVisibility(View.GONE);
                textViewEmpty.setVisibility(View.VISIBLE);
                textViewEmpty.setText("No se encontraron productos");
            } else {
                recyclerView.setVisibility(View.VISIBLE);
                textViewEmpty.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void onProductDeleted() {
        loadProducts();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts();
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

