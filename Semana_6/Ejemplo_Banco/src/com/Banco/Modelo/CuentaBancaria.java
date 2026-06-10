package com.Banco.Modelo;

public class CuentaBancaria{
    //Atributos
    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        setSaldo(saldoInicial);
    }

    //Metodos get y set
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //Operaciones
    public void depositar(double monto){
        if(monto <= 0){
            throw new IllegalArgumentException("No se permite depositos negativos");
        }

        this.saldo += monto;
    }

    public void retirar(double monto){
        if(monto <= 0){
            throw new IllegalArgumentException("No se permite depositos negativos");
        }

        if(monto > saldo){
            throw new IllegalArgumentException("No se puede retirar mas de lo que tiene en la cuenta");
        }

        this.saldo -= monto;
    }

    public void transferir(CuentaBancaria cuentaDestino, double monto){
        if (monto <= 0){
            throw new IllegalArgumentException("No se permite transferencias negativas");
        }

        if(monto > this.saldo){
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        this.saldo -= monto;
        cuentaDestino.depositar(monto);
    }

    @Override
    public String toString() {
        return "CuentaBancaria {" +
                "numero de cuenta='" + numeroCuenta + '\'' +
                ", titular = " + titular + '\'' +
                ", saldo = C$" + String.format("%.2f", saldo) +
                '}';
    }

}
