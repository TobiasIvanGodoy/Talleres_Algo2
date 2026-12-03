package aed;

public class ListaEnlazada<T> {
    private Nodo primero;
    private Nodo ultimo;
    private int largo;

    private class Nodo {
        T valor;
        Nodo siguiente; 
        Nodo anterior;
        Nodo (T v) {
            valor = v;
        siguiente = null;
        anterior = null;}
    }

    public ListaEnlazada() {
        primero = null;
        ultimo = null;
        largo = 0;
    }

    public int longitud() {
        return largo;
    }

    public void agregarAdelante(T elem) {
        Nodo nuevo = new Nodo(elem);
        nuevo.siguiente = primero; 
        nuevo.anterior = null;
        if (primero != null) {
            primero.anterior = nuevo;
        } else {
            ultimo = nuevo;
        }
        primero = nuevo;
        largo = largo + 1;
    }

    public void agregarAtras(T elem) {
        Nodo nuevo = new Nodo(elem);
        nuevo.siguiente = null;
        nuevo.anterior = ultimo;
        if (primero != null) {
            ultimo.siguiente = nuevo;
        } else {
            primero = nuevo;
        }
        ultimo = nuevo;
        largo = largo + 1;
    }

    public T obtener(int i) {
        int indice = 0;
        Nodo actual = primero;
        while (indice < i) {
            actual = actual.siguiente;
            indice = indice + 1;
        }
        return actual.valor;
    }

    public void eliminar(int i) {
        Nodo actual = primero;

        for (int j = 0; j  < i; j++) {
            actual = actual.siguiente;
        }

        Nodo prev = actual.anterior;
        Nodo post = actual.siguiente;
        
        if (prev != null) {
            prev.siguiente = post;
        } else {
            primero = post;
        }
        if (post != null) {
            post.anterior = prev;
        } else {
            ultimo = prev;
        }
        largo = largo - 1;
    }

    public void modificarPosicion(int indice, T elem) {
        int i = 0;
        Nodo actual = primero;
        while (i < indice) {
            actual = actual.siguiente;
            i = i + 1;
        }
        actual.valor = elem;
    }

    public ListaEnlazada(ListaEnlazada<T> lista) {
        primero = null;
        ultimo = null;
        largo = 0;
        
        ListaIterador it = lista.iterador();
        while (it.haySiguiente() == true) {
            agregarAtras(it.siguiente());
        }
    }
    
    @Override
    public String toString() {
        String res = "[";
        ListaIterador it = iterador();
        while (it.haySiguiente() == true) {
            res = res + it.siguiente();
            if (it.haySiguiente() == true) {
                res = res + ", ";
            }
        }
        res = res + "]";
        return res;
    }

    public class ListaIterador{
    	private int i;

        public boolean haySiguiente() {
	        return i != largo;
        }
        
        public boolean hayAnterior() {
	        return i != 0;
        }

        public T siguiente() {
	        T valor = obtener(i);
            i = i + 1;
            return valor;
        }
        

        public T anterior() {
	        T valor = obtener(i-1);
            i = i - 1;
            return valor;
        }
    }

    public ListaIterador iterador() {
	    ListaIterador it = new ListaIterador();
        it.i = 0;
        return it;
    }

}
