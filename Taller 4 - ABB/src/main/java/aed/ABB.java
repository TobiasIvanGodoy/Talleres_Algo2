package aed;

import java.util.*;

// Todos los tipos de datos "Comparables" tienen el método compareTo()
// elem1.compareTo(elem2) devuelve un entero. Si es mayor a 0, entonces elem1 > elem2
public class ABB<T extends Comparable<T>> {
    private Nodo _raiz;


    private class Nodo {
        private T valor;
        private Nodo izq;
        private Nodo der;
        private Nodo padre;

        public Nodo(T v) {
            valor = v;
            izq = null;
            der = null;
            padre = null;
        }
    }

    public ABB() {
        _raiz = null;
    }

    public int cardinal() {
        if (_raiz == null) {
            return 0;
        } else {
            ABB<T> ramaIzq = new ABB<>();
            ramaIzq._raiz = _raiz.izq;
            ABB<T> ramaDer = new ABB<>();
            ramaDer._raiz = _raiz.der;
            return 1 + ramaDer.cardinal() + ramaIzq.cardinal();
        }
    }

    public T minimo(){
        if (_raiz != null) {
            if (_raiz.izq != null)  {
                ABB<T> arbolIzquierdo = new ABB<>();
                arbolIzquierdo._raiz = _raiz.izq;
                return arbolIzquierdo.minimo();
            } else {
                return _raiz.valor;
            }
        } else {
            return null;
        }
    }

    public T maximo(){
        if (_raiz != null) {
            if (_raiz.der != null)  {
                ABB<T> arbolDerecho = new ABB<>();
                arbolDerecho._raiz = _raiz.der;
                return arbolDerecho.maximo();
            } else {
                return _raiz.valor;
            }
        } else {
            return null;
        }
    }

public void insertar(T elem){
    if (_raiz == null) {
        _raiz = new Nodo(elem);
    } else {
        int comp = _raiz.valor.compareTo(elem);
        if (comp == 0) {
        } else if (comp > 0) {
            if (_raiz.izq == null) {
                _raiz.izq = new Nodo(elem);
                _raiz.izq.padre = _raiz;
            } else {
                ABB<T> arbIzq = new ABB<>();
                arbIzq._raiz = _raiz.izq;
                arbIzq.insertar(elem); 
            }
        } else {
            if (_raiz.der == null) {
                _raiz.der = new Nodo(elem);
                _raiz.der.padre = _raiz;
            } else {
                ABB<T> arbDer = new ABB<>();
                arbDer._raiz = _raiz.der;
                arbDer.insertar(elem);
            }
        }
    }
}



    public boolean pertenece(T elem) {
        if (_raiz != null) {
            float comparacion = _raiz.valor.compareTo(elem);
            if (comparacion == 0) {
                return true;
            } else if (comparacion > 0){
                ABB<T> arbolIzquierdo = new ABB<>();
                arbolIzquierdo._raiz = _raiz.izq;
                return arbolIzquierdo.pertenece(elem);
            } else if (comparacion < 0){
                ABB<T> arbolDerecho = new ABB<>();
                arbolDerecho._raiz = _raiz.der;
                return arbolDerecho.pertenece(elem);
            }
        } 
        return false;
    }


    public void eliminar(T elem){
        Nodo objetivo = buscarNodo(_raiz, elem);
        if (objetivo != null) {
            if (objetivo.izq == null && objetivo.der == null) {
                if (objetivo.padre != null) {
                    if (objetivo.padre.izq == objetivo) {
                        objetivo.padre.izq = null;
                    } else {
                        objetivo.padre.der = null;
                    }
                } else {
                    _raiz = null;
                }
            } else if (objetivo.izq == null && objetivo.der != null) {
                Nodo derecho = objetivo.der;
                if (objetivo.padre == null) {
                    _raiz = derecho;
                } else {
                    if (objetivo.padre.izq == objetivo) {
                        objetivo.padre.izq = derecho;
                    } else {
                        objetivo.padre.der = derecho;
                    }
                }
                
                derecho.padre = objetivo.padre;

            } else if (objetivo.izq != null && objetivo.der == null) {
                Nodo izquierdo = objetivo.izq;
                if (objetivo.padre == null) {
                    _raiz = izquierdo;
                } else {
                    if (objetivo.padre.izq == objetivo) {
                        objetivo.padre.izq = izquierdo;
                    } else {
                        objetivo.padre.der = izquierdo;
                    }
                }
                
                izquierdo.padre = objetivo.padre;

            } else {
                Nodo sucesor = objetivo.der;
                while (sucesor.izq != null) {
                    sucesor = sucesor.izq;
                }
                objetivo.valor = sucesor.valor;
                ABB<T> subarbolDerecho = new ABB<>();
                subarbolDerecho._raiz = objetivo.der;
                subarbolDerecho.eliminar(sucesor.valor);
            }
        }
    }

    private Nodo buscarNodo(Nodo objetivo, T elem) {
        if (objetivo == null) {
            return null;
        } else {
            int comp = objetivo.valor.compareTo(elem);
            if (comp == 0) {
                return objetivo;
            } else if (comp > 0) {
                return buscarNodo(objetivo.izq, elem);
            } else {
                return buscarNodo(objetivo.der, elem);
            }
        }
        

    }

    public String toString(){
        String res = "{";
        ABB_Iterador it = iterador();
        while (it.haySiguiente() == true) {
            res = res + it.siguiente();
            if (it.haySiguiente() == true) {
                res = res + ",";
            }
        }
        res = res + "}";
        return res;
    }

    public class ABB_Iterador {
        private Nodo _actual;

        public boolean haySiguiente() {
             return _actual != null;
        }
    
        public T siguiente() {
            T valor = _actual.valor;
        if (_actual.der != null) {
            _actual = _actual.der;
            while (_actual.izq != null) {
                _actual = _actual.izq;
            }
        } else {
            Nodo padre = _actual.padre;
            while (padre != null && _actual == padre.der) {
                _actual = padre;
                padre = padre.padre;
            }
            _actual = padre;
        }
        return valor;
        }
    }

    public ABB_Iterador iterador() {
        ABB_Iterador it = new ABB_Iterador();
        Nodo primero = _raiz;
        if (primero != null) {
            while (primero.izq != null) {
                primero = primero.izq;
            }
        }
        it._actual = primero;
        return it;
    }

}
