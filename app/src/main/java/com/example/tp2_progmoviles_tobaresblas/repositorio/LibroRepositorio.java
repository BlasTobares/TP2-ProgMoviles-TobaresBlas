package com.example.tp2_progmoviles_tobaresblas.repositorio;

import com.example.tp2_progmoviles_tobaresblas.model.Libro;
import java.util.ArrayList;
import java.util.List;

public class LibroRepositorio {
    private static LibroRepositorio instancia;
    private final List<Libro> libros = new ArrayList<>();

    private LibroRepositorio() {
        libros.add(new Libro(
                "El Hobbit",
                "J.R.R. Tolkien",
                310,
                1937,
                "El Hobbit, o ida y vuelta es una novela de fantasía para niños del autor inglés J. R. R. Tolkien...",
                new String[] {"Fantasía", "Aventura"}
        ));
        libros.add(new Libro(
                "Cien Años de Soledad",
                "Gabriel García Márquez",
                417,
                1967,
                "La historia de la familia Buendía en el mítico pueblo de Macondo...",
                new String[] {"Realismo mágico", "Novela"}
        ));
        libros.add(new Libro(
                "La Voz del Gran Jefe",
                "Felipe Pigna",
                512,
                2017,
                "La vida de Jose de San Martin. Su carrera militar, intervenciones politicas y sus ideales.",
                new String[] {"Historia", "Argentina"}));
        libros.add(new Libro(
                "Herr Pep",
                "Martin Perarnau",
                310,
                2016,
                "La temporada de Pep Guardiola a cargo del Bayern Munich",
                new String[] {"Biografia", "Futbol"}));
    }

    public static synchronized LibroRepositorio getInstancia() {
        if (instancia == null) instancia = new LibroRepositorio();
        return instancia;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public Libro buscarPorTitulo(String consulta) {
        if (consulta == null) return null;
        String q = consulta.trim().toLowerCase();
        for (Libro l : libros) {
            if (l.getTitulo().toLowerCase().contains(q)) return l;
        }
        return null;
    }
}

