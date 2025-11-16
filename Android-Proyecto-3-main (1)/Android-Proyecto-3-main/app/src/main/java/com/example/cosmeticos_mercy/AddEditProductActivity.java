package com.example.cosmeticos_mercy;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.example.cosmeticos_mercy.database.DatabaseHelper;
import com.example.cosmeticos_mercy.models.Product;

public class AddEditProductActivity extends AppCompatActivity {

    private EditText editTextName, editTextDescription, editTextPrice, editTextStock;
    private Button buttonSave;
    private DatabaseHelper databaseHelper;
    private boolean isEdit = false;
    private int productId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_product);

        databaseHelper = new DatabaseHelper(this);

        // Vincular elementos del layout
        editTextName = findViewById(R.id.editTextProductName);
        editTextDescription = findViewById(R.id.editTextProductDescription);
        editTextPrice = findViewById(R.id.editTextProductPrice);
        editTextStock = findViewById(R.id.editTextProductStock);
        buttonSave = findViewById(R.id.buttonSaveProduct);

        // Verificar si es edición o creación
        isEdit = getIntent().getBooleanExtra("IS_EDIT", false);

        if (isEdit) {
            productId = getIntent().getIntExtra("PRODUCT_ID", -1);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Editar Producto");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
            loadProductData();
            buttonSave.setText("Actualizar Producto");
        } else {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Nuevo Producto");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
            buttonSave.setText("Guardar Producto");
        }

        buttonSave.setOnClickListener(v -> saveProduct());
    }

    private void loadProductData() {
        Product product = databaseHelper.getProduct(productId);
        if (product != null) {
            editTextName.setText(product.getName());
            editTextDescription.setText(product.getDescription());
            editTextPrice.setText(String.valueOf(product.getPrice()));
            editTextStock.setText(String.valueOf(product.getStock()));
        }
    }

    private void saveProduct() {
        String name = editTextName.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();
        String priceStr = editTextPrice.getText().toString().trim();
        String stockStr = editTextStock.getText().toString().trim();

        // Validaciones
        if (name.isEmpty()) {
            editTextName.setError("Ingresa el nombre del producto");
            editTextName.requestFocus();
            return;
        }

        if (priceStr.isEmpty()) {
            editTextPrice.setError("Ingresa el precio");
            editTextPrice.requestFocus();
            return;
        }

        if (stockStr.isEmpty()) {
            editTextStock.setError("Ingresa el stock");
            editTextStock.requestFocus();
            return;
        }

        double price;
        int stock;

        try {
            price = Double.parseDouble(priceStr);
            if (price < 0) {
                editTextPrice.setError("El precio debe ser positivo");
                editTextPrice.requestFocus();
                return;
            }
        } catch (NumberFormatException e) {
            editTextPrice.setError("Precio inválido");
            editTextPrice.requestFocus();
            return;
        }

        try {
            stock = Integer.parseInt(stockStr);
            if (stock < 0) {
                editTextStock.setError("El stock debe ser positivo");
                editTextStock.requestFocus();
                return;
            }
        } catch (NumberFormatException e) {
            editTextStock.setError("Stock inválido");
            editTextStock.requestFocus();
            return;
        }

        if (isEdit) {
            // Actualizar producto
            int result = databaseHelper.updateProduct(productId, name, description, price, stock);
            if (result > 0) {
                Toast.makeText(this, "Producto actualizado exitosamente", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error al actualizar producto", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Crear nuevo producto
            long result = databaseHelper.addProduct(name, description, price, stock);
            if (result != -1) {
                Toast.makeText(this, "Producto creado exitosamente", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error al crear producto", Toast.LENGTH_SHORT).show();
            }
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

