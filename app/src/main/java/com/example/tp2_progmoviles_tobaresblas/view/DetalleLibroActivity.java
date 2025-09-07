package com.example.tp2_progmoviles_tobaresblas.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp2_progmoviles_tobaresblas.R;
import com.example.tp2_progmoviles_tobaresblas.model.Libro;

public class DetalleLibroActivity extends AppCompatActivity {
    private static final String EXTRA_LIBRO = "extra_libro";

    public static void iniciar(Context context, Libro libro) {
        Intent intent = new Intent(context, DetalleLibroActivity.class);
        intent.putExtra(EXTRA_LIBRO, libro);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_libro);

        Libro libro = getIntent().getParcelableExtra(EXTRA_LIBRO);

        TextView txtTitulo = findViewById(R.id.txtDetalleTitulo);
        TextView txtAutor = findViewById(R.id.txtDetalleAutor);
        TextView txtPaginas = findViewById(R.id.txtDetallePaginas);
        TextView txtAnio = findViewById(R.id.txtDetalleAnio);
        TextView txtDescripcion = findViewById(R.id.txtDetalleDescripcion);

        if (libro != null) {
            txtTitulo.setText(libro.getTitulo());
            txtAutor.setText(libro.getAutor());
            txtPaginas.setText("Páginas: " + libro.getPaginas());
            txtAnio.setText("Año: " + libro.getAnio());
            txtDescripcion.setText(libro.getDescripcion());
        }
    }
}

