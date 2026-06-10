package Service;

import Model.Cliente;

import java.util.LinkedList;
import java.util.Queue;

public class GestorFilaBanco {
    private final Queue<Cliente> fila = new LinkedList<>();

    public void registrar(Cliente cliente){
        fila.offer(cliente);
    }

    public Cliente atenderCliente(){
        return fila.poll();
    }

    public int totalPendiente(){
        return fila.size();
    }
}
