package Service;

import Modelo.Cancion;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

public class ReproductorMusica {
    private final List<Cancion> cola = new LinkedList<>();
    private ListIterator<Cancion> cursor;
    private int indiceActual = 0;

    public void agregarCancion(Cancion c){
        cola.add(c);
        if(cursor == null){
            cursor = cola.listIterator();
        }
    }

    public void insertarEnPosicion(int indice, Cancion c){
        var it = cola.listIterator(indice);
        it.add(c);
    }

    public void siguiente(){
        if(indiceActual < cola.size() - 1){
            indiceActual++;
        }
    }

    public void anterior(){
        if(indiceActual > 0){
            indiceActual--;
        }
    }

    public Optional<Cancion> obtenerActual(){
        if(cola.isEmpty() || indiceActual < 0 || indiceActual >= cola.size()){
            return Optional.empty();
        }
        return Optional.of(cola.listIterator(indiceActual).next());
    }
}
