package com.example.tp2_progmoviles_tobaresblas.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tp2_progmoviles_tobaresblas.model.Libro;

public class DetalleViewModel extends ViewModel {

    private final MutableLiveData<Libro> book = new MutableLiveData<>();

    public void setBook(Libro b) { book.setValue(b); }
    public LiveData<Libro> getBook() { return book; }
}

