package com.banco.main;

import com.banco.modelo.CuentaBancaria;

public class Main {
    public static void main(String[] args) {
        try{
            // 1 Crear la cuenta
            CuentaBancaria cuenta = new CuentaBancaria("C20042026", "Ana García", 1500.00);
            System.out.println("Cuenta creada: " + cuenta);

            CuentaBancaria cuenta2 = new CuentaBancaria("C02200426", "Juana Caldera", 200.00);

            // 2 Depósito
            cuenta.depositar(205.50);
            System.out.println("Después de depósito: " + String.format("%.2f", cuenta.getSaldo()));

            // 3 Retiro
            cuenta.retirar(300.00);
            System.out.println("Después de retiro: " + String.format("%.2f", cuenta.getSaldo()));

            cuenta.transferir(cuenta2, 500);
            System.out.println("Despues de transferencia: " + cuenta2);
        }
        catch (IllegalArgumentException e)
        {
            System.err.println("Error de validación: " + e.getMessage());
        }


    }
}
