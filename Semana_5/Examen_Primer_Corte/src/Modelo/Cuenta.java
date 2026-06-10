package Modelo;

public class Cuenta {
    private String nombre;
    private String numeroCuenta;
    private double saldo;

    public Cuenta(String nombre, String numeroCuenta){
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.saldo = 0;
    }

    public String getNombre(){
        return nombre;
    }

    public String getNumeroCuenta(){
        return numeroCuenta;
    }

    public double getSaldo(){
        return saldo;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }
}