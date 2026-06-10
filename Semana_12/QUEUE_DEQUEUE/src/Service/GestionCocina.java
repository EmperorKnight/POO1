package Service;

import Model.Pedido;

import java.util.ArrayDeque;
import java.util.Queue;

public class GestionCocina {
    private final Queue<Pedido> pedidos = new ArrayDeque<>();

    public void recibirPedidos(Pedido pedido){
        pedidos.offer(pedido);
    }

    public Pedido prepararPedido(){
        return pedidos.poll();
    }
}
