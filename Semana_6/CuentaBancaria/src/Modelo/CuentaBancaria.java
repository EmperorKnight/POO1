package Modelo;

import java.util.Random;

public class CuentaBancaria {
    private String nombre;
    private int numeroCuenta;
    private double saldo;

    public CuentaBancaria(String nombre) {
        this.nombre = nombre;
        this.numeroCuenta = generarNumero();
        this.saldo = 0;
    }

    private int generarNumero(){
        Random random = new Random();
        return random.nextInt(1000);
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}