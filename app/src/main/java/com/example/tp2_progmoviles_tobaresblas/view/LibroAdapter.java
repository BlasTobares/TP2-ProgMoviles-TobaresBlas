package com.example.tp2_progmoviles_tobaresblas.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp2_progmoviles_tobaresblas.R;
import com.example.tp2_progmoviles_tobaresblas.model.Libro;

import java.util.List;

public class LibroAdapter extends RecyclerView.Adapter<LibroAdapter.LibroViewHolder> {
    private List<Libro> listaLibros;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Libro libro);
    }

    public LibroAdapter(List<Libro> listaLibros, OnItemClickListener listener) {
        this.listaLibros = listaLibros;
        this.listener = listener;
    }

    public void actualizarLista(List<Libro> nuevosLibros) {
        this.listaLibros = nuevosLibros;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LibroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_libro, parent, false);
        return new LibroViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull LibroViewHolder holder, int position) {
        Libro libro = listaLibros.get(position);
        holder.bind(libro, listener);
    }

    @Override
    public int getItemCount() {
        return listaLibros != null ? listaLibros.size() : 0;
    }

    static class LibroViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitulo, txtAutor;

        public LibroViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
            txtAutor = itemView.findViewById(R.id.txtAutor);
        }

        public void bind(final Libro libro, final OnItemClickListener listener) {
            txtTitulo.setText(libro.getTitulo());
            txtAutor.setText(libro.getAutor());

            itemView.setOnClickListener(v -> listener.onItemClick(libro));
        }
    }
}

