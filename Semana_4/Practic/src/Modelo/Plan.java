package Modelo;

public class Plan {
    private String nombre;
    private double precioMensual;
    private int minutosIncluidos;
    private double datosIncluidosGB;

    public Plan(String nombre, double precioMensual, int minutosIncluidos, double datosIncluidosGB){
        this.nombre = nombre;
        this.precioMensual = precioMensual;
        this.minutosIncluidos = minutosIncluidos;
        this.datosIncluidosGB = datosIncluidosGB;
    }

    public double calcularCosto(int minutos, double datos){
        double costoExtra = 0;

        if(minutos > minutosIncluidos){
            costoExtra += (minutos - minutosIncluidos) * 0.1;
        }

        if(datos > datosIncluidosGB){
            costoExtra += (datos - datosIncluidosGB) * 0.5;
        }

        return precioMensual + costoExtra;
    }

}
