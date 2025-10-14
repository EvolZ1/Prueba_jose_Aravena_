package com.example.prueba_jose_aravena;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.graphics.Insets;
import androidx.activity.EdgeToEdge;

import java.util.ArrayList;

public class lista_tareas extends AppCompatActivity {

    private RecyclerView recyclerView;
    private adaptador_tarea adaptador;
    private ArrayList<Tarea_name> lista;
    private Button btnAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_tareas);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.vista);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        lista = new ArrayList<>();
        adaptador = new adaptador_tarea(lista);
        recyclerView.setAdapter(adaptador);

        btnAgregar = findViewById(R.id.agregar);
        btnAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(lista_tareas.this, AgregarTarea.class);
            startActivityForResult(intent, 1);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode == 1 && resultCode == RESULT_OK && data != null){
            String nombre = data.getStringExtra("nombre");
            String categoria = data.getStringExtra("categoria");
            String prioridad = data.getStringExtra("prioridad");
            String estado = data.getStringExtra("estado");

            lista.add(new Tarea_name(nombre, categoria, prioridad, estado));
            adaptador.notifyDataSetChanged();
        }
    }
}
