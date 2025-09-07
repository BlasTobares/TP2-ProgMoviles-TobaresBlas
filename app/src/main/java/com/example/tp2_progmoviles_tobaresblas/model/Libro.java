package com.example.tp2_progmoviles_tobaresblas.model;

import android.os.Parcel;
import android.os.Parcelable;

public class Libro implements Parcelable {
    private String titulo;
    private String autor;
    private int paginas;
    private int anio;
    private String descripcion;
    private String[] etiquetas;

    public Libro(String titulo, String autor, int paginas, int anio, String descripcion, String[] etiquetas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.anio = anio;
        this.descripcion = descripcion;
        this.etiquetas = etiquetas;
    }

    protected Libro(Parcel in) {
        titulo = in.readString();
        autor = in.readString();
        paginas = in.readInt();
        anio = in.readInt();
        descripcion = in.readString();
        etiquetas = in.createStringArray();
    }

    public static final Creator<Libro> CREATOR = new Creator<Libro>() {
        @Override
        public Libro createFromParcel(Parcel in) {
            return new Libro(in);
        }
        @Override
        public Libro[] newArray(int size) {
            return new Libro[size];
        }
    };

    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getPaginas() { return paginas; }
    public int getAnio() { return anio; }
    public String getDescripcion() { return descripcion; }
    public String[] getEtiquetas() { return etiquetas; }

    @Override
    public int describeContents() {
        return 0;
    }
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(titulo);
        dest.writeString(autor);
        dest.writeInt(paginas);
        dest.writeInt(anio);
        dest.writeString(descripcion);
        dest.writeStringArray(etiquetas);
    }
}

