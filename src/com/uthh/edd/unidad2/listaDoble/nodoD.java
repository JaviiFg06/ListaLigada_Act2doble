package com.uthh.edd.unidad2.listaDoble;

/**
 *
 * @author Javier de Jesus
 */
public class nodoD {

    private int dato;          // valor almacenado en el nodo
    private nodoD anterior;    // referencia al nodo previo (null si es la cabeza)
    private nodoD siguiente;   // referencia al nodo siguiente (null si es la cola)

    // Constructores
    public nodoD(int dato) {
        this.dato = dato;
        this.anterior = null;
        this.siguiente = null;
    }

    public nodoD(int dato, nodoD anterior, nodoD siguiente) {
        this.dato = dato;
        this.anterior = anterior;
        this.siguiente = siguiente;
    }

    // Getters y Setters
    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public nodoD getAnterior() {
        return anterior;
    }

    public void setAnterior(nodoD anterior) {
        this.anterior = anterior;
    }

    public nodoD getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(nodoD siguiente) {
        this.siguiente = siguiente;
    }
}
