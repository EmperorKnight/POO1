package Modelo;

public abstract class AccionesGenerales {
    protected double cantidadPagar;

    public AccionesGenerales(double cantidadPagar) {
        this.cantidadPagar = cantidadPagar;
    }

    public abstract double pagar();
    public abstract void descripcion();

    public double getCantidadPagar() {
        return cantidadPagar;
    }
}
