package com.ejemplo.model;

public class Pila<T> {

    private Nodo<T> tope; // referencia al nodo superior
    private int size;     // cantidad de elementos en la pila

    public Pila() {
        this.tope = null;
        this.size = 0;
    }

    /** Inserta un elemento en la cima de la pila */
    public void push(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.setSiguiente(tope); // enlazar al anterior tope
        tope = nuevo;             // actualizar tope
        size++;
    }

    /** Extrae y devuelve el elemento de la cima de la pila */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        T dato = tope.getDato();
        tope = tope.getSiguiente(); // avanzar al siguiente
        size--;
        return dato;
    }

    /** Devuelve el elemento de la cima sin quitarlo */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return tope.getDato();
    }

    /** Indica si la pila está vacía */
    public boolean isEmpty() {
        return tope == null;
    }

    /** Devuelve cuántos elementos hay en la pila */
    public int size() {
        return size;
    }
}
