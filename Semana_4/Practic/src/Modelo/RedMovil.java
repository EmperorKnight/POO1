package Modelo;

import java.util.ArrayList;
import java.util.List;

public class RedMovil {
    private String nombre;
    private String cobertura;
    private List<Operadora> operadoras;

    public RedMovil(String nombre, String cobertura){
        this.nombre = nombre;
        this.cobertura = cobertura;
        this.operadoras = new ArrayList<>();
    }

    public void agregarOperadora(Operadora d){
        operadoras.add(d);
    }

    public void eliminarOperadora(String nombre){
        Operadora encontrado = buscarOperadora(nombre);
        if(encontrado != null){
            operadoras.remove(encontrado);
        }
    }

    public Operadora buscarOperadora(String nombre) {
        for(Operadora o : operadoras) {
            if (o.getNombre().equals(nombre)) {
                return o;
            }
        }
        return null;
    }

}