package Modelo;

import java.util.ArrayList;
import java.util.List;

public class Operadora {
    private String nombre;
    private String codigo;
    private List<Telefono> telefonos;

    public Operadora(String nombre, String codigo){
        this.nombre = nombre;
        this.codigo = codigo;
        this.telefonos = new ArrayList<>();
    }

    public void activarLinea(Telefono telefono, Plan plan){
        telefonos.add(telefono);
    }

    public void desactivarLinea(String numero){
        Telefono encontrado = buscarTelefono(numero);
        if(encontrado != null){
            telefonos.remove(encontrado);
        }
    }

    public Telefono buscarTelefono(String numero){
        for(Telefono t : telefonos){
            if(t.getNumero().equals(numero)){
                return t;
            }
        }
        return null;
    }

    public String getNombre(){
        return nombre;
    }

}
