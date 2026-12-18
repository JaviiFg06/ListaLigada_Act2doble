package com.uthh.edd.unidad2.listaDoble;

/**
 *
 * @author Javier de Jesus
 */
public class listaDoble {

    private nodoD cabeza;  
    private nodoD cola;     
    private int tamanio;    

    public listaDoble() {
        this.cabeza = null;
        this.cola = null;
        this.tamanio = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void insertarInicio(int dato) {
        nodoD nuevo = new nodoD(dato);

        if (estaVacia()) {
            // Un solo elemento: es cabeza y cola a la vez
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);   
            cabeza.setAnterior(nuevo);    
            cabeza = nuevo;               
        }
        tamanio++;
    }

    public void insertarFinal(int dato) {
        nodoD nuevo = new nodoD(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.setAnterior(cola);      
            cola.setSiguiente(nuevo);     
            cola = nuevo;                 
        }
        tamanio++;
    }
    
    public void insertarEnPosicion(int pos, int dato) {
        if (pos < 0 || pos > tamanio) {
            throw new IndexOutOfBoundsException(
                    "Posicion fuera de rango: " + pos + " (tamanio = " + tamanio + ")");
        }

        if (pos == 0) {
            insertarInicio(dato);
            return;
        }
        if (pos == tamanio) {
            insertarFinal(dato);
            return;
        }

        // Caso intermedio: existe un nodo en pos (actual) y otro antes (previo)
        nodoD actual = obtenerNodo(pos);
        nodoD previo = actual.getAnterior();
        nodoD nuevo = new nodoD(dato, previo, actual);

        previo.setSiguiente(nuevo);
        actual.setAnterior(nuevo);
        tamanio++;
    }

    public void insertarOrdenado(int dato) {
        // Casos extremos: vacia, menor que la cabeza o mayor/igual que la cola
        if (estaVacia() || dato < cabeza.getDato()) {
            insertarInicio(dato);
            return;
        }
        if (dato >= cola.getDato()) {
            insertarFinal(dato);
            return;
        }

        // Caso intermedio: buscar el primer nodo con valor mayor al dato
        nodoD actual = cabeza;
        while (actual != null && actual.getDato() <= dato) {
            actual = actual.getSiguiente();
        }
        // actual nunca es null aqui (dato < cola), y tiene anterior (dato >= cabeza)
        nodoD previo = actual.getAnterior();
        nodoD nuevo = new nodoD(dato, previo, actual);

        previo.setSiguiente(nuevo);
        actual.setAnterior(nuevo);
        tamanio++;
    }

    /** Elimina el primer elemento. Devuelve false si la lista estaba vacia. */
    public boolean eliminarPrimero() {
        if (estaVacia()) {
            return false;
        }
        desenlazar(cabeza);
        return true;
    }

    /** Elimina el ultimo elemento. Devuelve false si la lista estaba vacia. */
    public boolean eliminarUltimo() {
        if (estaVacia()) {
            return false;
        }
        desenlazar(cola);
        return true;
    }

    public boolean eliminarPorValor(int x) {
        nodoD actual = cabeza;

        while (actual != null) {
            if (actual.getDato() == x) {
                desenlazar(actual);
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public int eliminarEnPosicion(int pos) {
        if (pos < 0 || pos >= tamanio) {
            throw new IndexOutOfBoundsException(
                    "Posicion fuera de rango: " + pos + " (tamanio = " + tamanio + ")");
        }
        nodoD objetivo = obtenerNodo(pos);
        int dato = objetivo.getDato();
        desenlazar(objetivo);
        return dato;
    }

    private void desenlazar(nodoD n) {
        nodoD prev = n.getAnterior();
        nodoD sig = n.getSiguiente();

        if (prev == null) {
            cabeza = sig;               
        } else {
            prev.setSiguiente(sig);
        }

        if (sig == null) {
            cola = prev;                
        } else {
            sig.setAnterior(prev);
        }

        // Aislar el nodo eliminado
        n.setAnterior(null);
        n.setSiguiente(null);
        tamanio--;
    }
    public boolean buscar(int x) {
        return indiceDe(x) != -1;
    }

    public int indiceDe(int x) {
        nodoD actual = cabeza;
        int i = 0;

        while (actual != null) {
            if (actual.getDato() == x) {
                return i;
            }
            actual = actual.getSiguiente();
            i++;
        }
        return -1;
    }

    
    public int obtener(int pos) {
        if (pos < 0 || pos >= tamanio) {
            throw new IndexOutOfBoundsException(
                    "Posicion fuera de rango: " + pos + " (tamanio = " + tamanio + ")");
        }
        return obtenerNodo(pos).getDato();
    }

  
    private nodoD obtenerNodo(int pos) {
        nodoD aux;

        if (pos < tamanio / 2) {
            aux = cabeza;
            for (int i = 0; i < pos; i++) {
                aux = aux.getSiguiente();
            }
        } else {
            aux = cola;
            for (int i = tamanio - 1; i > pos; i--) {
                aux = aux.getAnterior();
            }
        }
        return aux;
    }


    public String imprimirAdelante() {
        StringBuilder sb = new StringBuilder("null");
        nodoD aux = cabeza;

        while (aux != null) {
            sb.append(" <-> [").append(aux.getDato()).append("]");
            aux = aux.getSiguiente();
        }
        return sb.append(" <-> null").toString();
    }

    public String imprimirAtras() {
        StringBuilder sb = new StringBuilder("null");
        nodoD aux = cola;

        while (aux != null) {
            sb.append(" <-> [").append(aux.getDato()).append("]");
            aux = aux.getAnterior();
        }
        return sb.append(" <-> null").toString();
    }

    @Override
    public String toString() {
        return imprimirAdelante();
    }

    public boolean verificarEnlaces() {
        if (cabeza == null || cola == null) {
            return cabeza == null && cola == null && tamanio == 0;
        }
        if (cabeza.getAnterior() != null || cola.getSiguiente() != null) {
            return false;
        }

        int contAdelante = 0;
        nodoD aux = cabeza;
        nodoD previo = null;
        while (aux != null) {
            if (aux.getAnterior() != previo) {
                return false;
            }
            previo = aux;
            aux = aux.getSiguiente();
            contAdelante++;
        }
        if (previo != cola) {
            return false;
        }

        int contAtras = 0;
        aux = cola;
        while (aux != null) {
            aux = aux.getAnterior();
            contAtras++;
        }
        return contAdelante == tamanio && contAtras == tamanio;
    }
}
