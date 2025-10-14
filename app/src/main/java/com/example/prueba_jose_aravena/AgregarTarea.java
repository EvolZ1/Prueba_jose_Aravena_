package com.example.prueba_jose_aravena;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.graphics.Insets;
import androidx.activity.EdgeToEdge;

public class AgregarTarea extends AppCompatActivity {

    private EditText edtNombre, edtCategoria, edtPrioridad, edtEstado;
    private Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.agregar_tarea);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtNombre = findViewById(R.id.nombre);
        edtCategoria = findViewById(R.id.edtCategoria);
        edtPrioridad = findViewById(R.id.edtPrioridad);
        edtEstado = findViewById(R.id.edtEstado);
        btnGuardar = findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(v -> {
            String nombre = edtNombre.getText().toString();
            String categoria = edtCategoria.getText().toString();
            String prioridad = edtPrioridad.getText().toString();
            String estado = edtEstado.getText().toString();

            if(nombre.isEmpty() || categoria.isEmpty() || prioridad.isEmpty() || estado.isEmpty()){
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("nombre", nombre);
                resultIntent.putExtra("categoria", categoria);
                resultIntent.putExtra("prioridad", prioridad);
                resultIntent.putExtra("estado", estado);

                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}
