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

public class inicio_sesion extends AppCompatActivity {

    private EditText edtUsuario, edtPassword;
    private Button btnLogin;

    // Usuario y contraseña predefinidos
    private final String USUARIO = "admin";
    private final String PASSWORD = "1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio_sesion);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtUsuario = findViewById(R.id.nombre);
        edtPassword = findViewById(R.id.Password);
        btnLogin = findViewById(R.id.login);

        btnLogin.setOnClickListener(v -> {
            String usuario = edtUsuario.getText().toString();
            String password = edtPassword.getText().toString();

            if(usuario.equals(USUARIO) && password.equals(PASSWORD)){
                // Login correcto → abrir MainActivity
                Intent intent = new Intent(inicio_sesion.this, MainActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
