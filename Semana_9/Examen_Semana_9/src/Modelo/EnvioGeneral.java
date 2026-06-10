package Modelo;

public abstract class EnvioGeneral {
    private final String codigo;
    private final String nombreCliente;
    private final double pesoKG;
    private final double distancia;
    private final Estado estado;

    public EnvioGeneral(String codigo, String nombreCliente, double pesoKG, double distancia, Estado estado) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.pesoKG = pesoKG;
        this.distancia = distancia;
        this.estado = estado;
    }

    public abstract double calculo();
    public abstract void imprimir();

    public double  getPesoKG() {
        return pesoKG;
    }

    public double getDistancia() {
        return distancia;
    }

    public Estado getEstado() {
        return estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }
}
