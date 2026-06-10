package Biblioteca_Servicios;

import Biblioteca_Modelo.Prestamo;

public class Servicio_Prestamo {

    public void procesarPrestamo(Prestamo prestamo){
        prestamo.realizarPrestamo();
    }

    public void procesarDevolucion(Prestamo prestamo){
        prestamo.devolverLibro();
    }
}
