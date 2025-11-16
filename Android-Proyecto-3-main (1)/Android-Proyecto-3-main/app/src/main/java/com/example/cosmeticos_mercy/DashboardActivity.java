package com.example.cosmeticos_mercy;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class DashboardActivity extends AppCompatActivity {

    private TextView textViewWelcome;
    private Button buttonProducts, buttonSales, buttonLogout;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        // Vincular elementos del layout
        textViewWelcome = findViewById(R.id.textViewWelcome);
        buttonProducts = findViewById(R.id.buttonProducts);
        buttonSales = findViewById(R.id.buttonSales);
        buttonLogout = findViewById(R.id.buttonLogout);

        // Mostrar nombre de usuario
        String username = sharedPreferences.getString("username", "Usuario");
        textViewWelcome.setText("Bienvenido, " + username);

        // Configurar listener del botón de productos
        buttonProducts.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ProductsActivity.class);
            startActivity(intent);
        });

        // Configurar listener del botón de ventas
        buttonSales.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, SalesActivity.class);
            startActivity(intent);
        });

        // Configurar listener del botón de cerrar sesión
        buttonLogout.setOnClickListener(v -> logout());
    }

    private void logout() {
        // Limpiar sesión
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        // Redirigir a login
        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        // Deshabilitar el botón de retroceso en el dashboard
        // Para evitar volver al login sin cerrar sesión
    }
}

