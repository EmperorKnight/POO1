package com.banco.modelo;

public class CuentaBancaria {

    // Atributos privados
    private String numeroCuenta;
    private String titular;
    private double saldo;

    // Constructor
    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial)
    {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        setSaldo(saldoInicial);
    }

    // Métodos get y set
    public String getNumeroCuenta(){
        return numeroCuenta;
    }

    public void setNumeroCuenta(){
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular()
    {
        return titular;
    }

    public void setTitular(String titular)
    {
        this.titular = titular;
    }

    public double getSaldo()
    {
        return saldo;
    }

    public void setSaldo(double saldo)
    {
        if(saldo < 0){
            throw new IllegalArgumentException("No se permiten saldos negativos");
        }
        this.saldo = saldo;
    }

    // Operaciones
    public void depositar(double monto)
    {
        if(monto <= 0){
            throw new IllegalArgumentException("No se permiten depósito negativos");
        }
        this.saldo += monto;
    }

    public void retirar(double monto){
        if(monto <= 0){
            throw new IllegalArgumentException("No se permiten retiros negativos");
        }

        if(monto > this.saldo)
        {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }
        this.saldo -= monto;
    }

    public void transferir(CuentaBancaria cuentaDestino, double monto){
        if(monto <= 0){
            throw new IllegalArgumentException("No se pueden realizar transferencias negativas");
        }
        if(monto > this.saldo){
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        this.saldo -= monto;
        cuentaDestino.depositar(monto);
    }

    @Override
    public String toString() {
        return "Cuenta Bancaria {"+
                "número de cuenta = " + numeroCuenta +
                ", titular = " + titular +
                ", saldo = C$" + String.format("%.2f", saldo) +
                "}";
    }
}
