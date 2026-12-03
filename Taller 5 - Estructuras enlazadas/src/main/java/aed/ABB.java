package aed;

import javax.swing.plaf.TreeUI;

public class ABB<T extends Comparable<T>> {
    private Nodo raiz;


    private class Nodo {
        private T valor;
        private Nodo der;
        private Nodo izq;
        private Nodo padre;
        
        public Nodo(T v) {
            valor = v;
            izq = null;
            der = null;
            padre = null;
        }
    }

    public class HandleABB implements Handle<T> {
        private Nodo apuntado;

        private HandleABB (Nodo n) {
            this.apuntado = n;
        }

        public T valor(){
            return apuntado.valor;
        }
        
        public void eliminar() {
            ABB.this.eliminar(apuntado.valor);
        }

        @Override
            public String toString() {
                if (valor() != null) {
                    return valor().toString();
                } else {
                    return "null";
                }
            }
    }

    

    public ABB() {
        raiz = null;
    }

    public int cardinal() {
        if (raiz == null) {
            return 0;
        } else {
            ABB<T> ramaIzq = new ABB<>();
            ramaIzq.raiz = raiz.izq;
            ABB<T> ramaDer = new ABB<>();
            ramaDer.raiz = raiz.der;
            return 1 + ramaDer.cardinal() + ramaIzq.cardinal();
        }
    }

    public T minimo(){
        if (raiz != null) {
            Nodo min = raiz;
            while (min.izq != null) {
                min = min.izq;
            }
            return min.valor;
        }
        return null;
    }

    public T maximo() {
        if (raiz != null) {
            Nodo max = raiz;
            while (max.der != null) {
                max = max.der;
            }
            return max.valor;
        }
        return null;
    }
    public HandleABB insertar(T elem){
        if (this.pertenece(elem) == false) {
            Nodo punto = new Nodo(elem);
            HandleABB guardarPunto = new HandleABB(punto);
            if (raiz != null) {
                recursion(raiz, punto);
            } else {
                raiz = punto;
            }
            return guardarPunto;
        } else {
            return null;
        }
    }
    
    public void recursion(Nodo r, Nodo p) {
        int com = r.valor.compareTo(p.valor);
        if (com > 0) {
            if (r.izq != null) {
                recursion(r.izq, p);
            } else {
                r.izq = p;
                p.padre = r;
            }
        } else if (com < 0) {
            if (r.der != null) {
                recursion(r.der, p);
            } else {
                r.der = p;
                p.padre = r;
            }
        }
    }

    public boolean pertenece(T elem){
        if (raiz != null) {
            int com = raiz.valor.compareTo(elem);
            if (com == 0) {
                return true;
            } else if (com > 0){
                ABB<T> izq = new ABB<>();
                izq.raiz = raiz.izq;
                return izq.pertenece(elem);
            } else {
                ABB<T> der = new ABB<>();
                der.raiz = raiz.der;
                return der.pertenece(elem);
            }
        } else {
            return false;
        }
    }

    public void eliminar(T elem) {
    Nodo objetivo = buscarNodo(raiz, elem);
    if (objetivo == null) return;

    eliminarNodo(objetivo);
    }   

    private void eliminarNodo(Nodo objetivo) {
        if (objetivo.izq == null && objetivo.der == null) {
            reemplazarEnPadre(objetivo, null);
        } else if (objetivo.izq == null) {
            reemplazarEnPadre(objetivo, objetivo.der);
        } else if (objetivo.der == null) {
        reemplazarEnPadre(objetivo, objetivo.izq);
        } else {
            Nodo sucesor = objetivo.der;
            while (sucesor.izq != null) {
                sucesor = sucesor.izq;
            }
            objetivo.valor = sucesor.valor;
            eliminarNodo(sucesor);
        }
    }
    private void reemplazarEnPadre(Nodo objetivo, Nodo nuevo) {
        if (objetivo.padre == null) {
            raiz = nuevo;
            if (nuevo != null) {
                nuevo.padre = null;
            }
        } else {
            if (objetivo.padre.izq == objetivo) {
                objetivo.padre.izq = nuevo;
            } else {
                objetivo.padre.der = nuevo;
            }
            if (nuevo != null) {
                nuevo.padre = objetivo.padre;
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


    @Override
    public String toString(){
        String res = "{";
        ABB_Iterador it = iterador();
        while (it.haySiguiente() == true) {
            res = res + it.siguiente();
            if (it.haySiguiente() == true) {
                res = res + ", ";
            }
        }
        res = res + "}";
        return res;
    }

    public class ABB_Iterador {
        private Nodo actual;

        public boolean haySiguiente(){
            return actual != null;
        }

        public T siguiente() {
            T valor = actual.valor;
            if (actual.der != null) {
                actual = actual.der;
                while (actual.izq != null) {
                    actual = actual.izq;
                }
            } else {
                Nodo padre = actual.padre;
                while (padre != null && actual == padre.der) {
                    actual = padre;
                    padre = padre.padre;
                }
                actual = padre;
            }
            return valor;
        }
    }

    public ABB_Iterador iterador() {
        ABB_Iterador it = new ABB_Iterador();
        if (raiz == null) {
            it.actual = null;
            return it;
        }

        Nodo primero = raiz;
        while (primero.izq != null) {
            primero = primero.izq;
        }
        it.actual = primero;
        return it;
    }
    
}
