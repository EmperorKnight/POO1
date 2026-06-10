package Modelo;

import java.util.Scanner;

public class Envio {
    public static void main(String[] args) {

        Cliente cliente = new Cliente(10920, "Juana del arco", "9012 5678");
        OrdenEnvio oden = new OrdenEnvio("F90G", cliente);

        Paquete paquete1 = new Paquete("En el extremo sur del planeta",9.8, 3);
        Paquete paquete2 = new Paquete("En el extremo norte del planeta", 4, 9);

        DetalleEnvio details1 = new DetalleEnvio(paquete1);
        DetalleEnvio details2 = new DetalleEnvio(paquete2);

        oden.agregarDetalle(details1);
        oden.agregarDetalle(details2);

        oden.mostrarDetalle();

    }
}
