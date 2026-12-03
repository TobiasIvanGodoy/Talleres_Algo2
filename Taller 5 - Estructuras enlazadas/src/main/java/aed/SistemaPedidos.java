package aed;

import aed.ABB.HandleABB;

public class SistemaPedidos {
    private ListaEnlazada<Handle<Pedido>> listaPedidos;
    private ABB<Pedido> arbolpedidos;

    public SistemaPedidos(){
        listaPedidos = new ListaEnlazada<>();
        arbolpedidos = new ABB<>();
    }

    public void agregarPedido(Pedido pedido){
        Handle<Pedido> manija = arbolpedidos.insertar(pedido);
        listaPedidos.agregarAtras(manija);
    }

    public Pedido proximoPedido(){
        Pedido p = listaPedidos.obtener(0).valor();
        listaPedidos.eliminar(0);
        arbolpedidos.eliminar(p);
        return p;

    }

    public Pedido pedidoMenorId(){
        return arbolpedidos.minimo();
    }

    public String obtenerPedidosEnOrdenDeLlegada(){
        return listaPedidos.toString();
    }

    public String obtenerPedidosOrdenadosPorId(){
        return arbolpedidos.toString();
    }
}