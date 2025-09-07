/*package com.example.tp2_progmoviles_tobaresblas.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tp2_progmoviles_tobaresblas.model.Libro;
import com.example.tp2_progmoviles_tobaresblas.repositorio.LibroRepositorio;

import java.util.List;

public class LibroViewModel extends ViewModel {
    private final MutableLiveData<List<Libro>> _libros = new MutableLiveData<>();
    public LiveData<List<Libro>> libros = _libros;

    private final MutableLiveData<Libro> _libroSeleccionado = new MutableLiveData<>();
    public LiveData<Libro> libroSeleccionado = _libroSeleccionado;

    public LibroViewModel() {
        cargarLibros();
    }

    private void cargarLibros() {
        _libros.setValue(LibroRepositorio.getInstancia().getLibros());
    }

    public void seleccionarLibro(Libro libro) {
        _libroSeleccionado.setValue(libro);
    }

    public void buscarLibro(String consulta) {
        Libro l = LibroRepositorio.getInstancia().buscarPorTitulo(consulta);
        _libroSeleccionado.setValue(l);
    }
}
*/

package com.example.tp2_progmoviles_tobaresblas.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tp2_progmoviles_tobaresblas.model.Libro;
import com.example.tp2_progmoviles_tobaresblas.repositorio.LibroRepositorio;

import java.util.ArrayList;
import java.util.List;

public class LibroViewModel extends ViewModel {
    private final MutableLiveData<List<Libro>> _libros = new MutableLiveData<>();
    public LiveData<List<Libro>> libros = _libros;

    public LibroViewModel() {
        cargarLibros();
    }

    private void cargarLibros() {
        _libros.setValue(LibroRepositorio.getInstancia().getLibros());
    }

    public void buscarLibro(String consulta) {
        if (consulta == null || consulta.trim().isEmpty()) {
            // si no hay texto, mostramos todos
            _libros.setValue(LibroRepositorio.getInstancia().getLibros());
        } else {
            String q = consulta.toLowerCase();
            List<Libro> todos = LibroRepositorio.getInstancia().getLibros();
            List<Libro> filtrados = new ArrayList<>();

            for (Libro l : todos) {
                if (l.getTitulo().toLowerCase().contains(q) ||
                        l.getAutor().toLowerCase().contains(q)) {
                    filtrados.add(l);
                }
            }
            _libros.setValue(filtrados);
        }
    }
}



