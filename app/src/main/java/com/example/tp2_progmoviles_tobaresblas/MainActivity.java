package com.example.tp2_progmoviles_tobaresblas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp2_progmoviles_tobaresblas.view.ListaLibrosActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnVerLibros = findViewById(R.id.btnVerLibros);

        // Al hacer clic en el botón, abrir la actividad de lista de libros
        btnVerLibros.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListaLibrosActivity.class);
            startActivity(intent);
        });
    }
}
