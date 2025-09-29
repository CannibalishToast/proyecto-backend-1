package com.ejemplo.model;

public class Nodo<T> {
    private T dato;           // el dato almacenado
    private Nodo<T> siguiente; // referencia al siguiente nodo (debajo en la pila)

    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    public Nodo<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}
