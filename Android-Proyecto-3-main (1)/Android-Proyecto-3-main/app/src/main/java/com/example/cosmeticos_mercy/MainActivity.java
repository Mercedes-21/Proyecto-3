package com.example.cosmeticos_mercy;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private TextView textViewSaludo;
    private Button buttonSaludar;
    private EditText editTextNombre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincular elementos del layout
        textViewSaludo = findViewById(R.id.textViewSaludo);
        buttonSaludar = findViewById(R.id.buttonSaludar);
        editTextNombre = findViewById(R.id.editTextNombre);

        // Configurar listener del botón
        buttonSaludar.setOnClickListener(v -> {
            String nombre = editTextNombre.getText().toString().trim();

            if (nombre.isEmpty()) {
                Toast.makeText(this, "Por favor ingresa tu nombre",
                    Toast.LENGTH_SHORT).show();
            } else {
                String saludo = "¡Hola " + nombre + "!";
                textViewSaludo.setText(saludo);

                Toast.makeText(this, "Bienvenido " + nombre,
                    Toast.LENGTH_LONG).show();
            }
        });
    }
}

