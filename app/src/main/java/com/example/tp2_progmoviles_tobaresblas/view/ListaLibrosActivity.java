/*package com.example.tp2_progmoviles_tobaresblas.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp2_progmoviles_tobaresblas.R;
import com.example.tp2_progmoviles_tobaresblas.viewmodel.LibroViewModel;

import java.util.ArrayList;

public class ListaLibrosActivity extends AppCompatActivity {
    private LibroViewModel viewModel;
    private LibroAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_libros);

        // Referencias al layout
        EditText editBuscar = findViewById(R.id.editBuscar);
        RecyclerView recyclerLibros = findViewById(R.id.recyclerLibros);

        // Configuración del RecyclerView
        recyclerLibros.setLayoutManager(new LinearLayoutManager(this));
        adapter = new LibroAdapter(new ArrayList<>(), libro -> {
            // abrir detalle
            DetalleLibroActivity.iniciar(this, libro);
        });
        recyclerLibros.setAdapter(adapter);

        // Inicializar ViewModel
        viewModel = new ViewModelProvider(this).get(LibroViewModel.class);

        // Observadores de LiveData
        viewModel.libros.observe(this, libros -> adapter.actualizarLista(libros));

        editBuscar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) {
                viewModel.buscarLibro(s.toString());
            }
        });

        viewModel.libroSeleccionado.observe(this, libro -> {
            if (libro != null) {
                DetalleLibroActivity.iniciar(this, libro);
            }
        });
    }
}
*/

package com.example.tp2_progmoviles_tobaresblas.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp2_progmoviles_tobaresblas.R;
import com.example.tp2_progmoviles_tobaresblas.viewmodel.LibroViewModel;

import java.util.ArrayList;

public class ListaLibrosActivity extends AppCompatActivity {
    private LibroViewModel viewModel;
    private LibroAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_libros);

        // Referencias al layout
        EditText editBuscar = findViewById(R.id.editBuscar);
        RecyclerView recyclerLibros = findViewById(R.id.recyclerLibros);

        // Configuración del RecyclerView
        recyclerLibros.setLayoutManager(new LinearLayoutManager(this));
        adapter = new LibroAdapter(new ArrayList<>(), libro -> {
            // abrir detalle al tocar un libro
            DetalleLibroActivity.iniciar(this, libro);
        });
        recyclerLibros.setAdapter(adapter);

        // Inicializar ViewModel
        viewModel = new ViewModelProvider(this).get(LibroViewModel.class);

        // Observador de la lista de libros
        viewModel.libros.observe(this, libros -> adapter.actualizarLista(libros));

        // Buscador
        editBuscar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) {
                viewModel.buscarLibro(s.toString());
            }
        });
    }
}


