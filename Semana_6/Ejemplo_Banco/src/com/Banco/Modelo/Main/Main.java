package com.Banco.Modelo.Main;

import com.Banco.Modelo.CuentaBancaria;

public class Main {
    public static void main(String[] args) {
        try {
            //1. Crear la cuenta
            CuentaBancaria cuenta = new CuentaBancaria("C20042026", "Ana Garcia", 1000);
            System.out.println("Cuenta creada: " + cuenta);

            CuentaBancaria cuenta2 = new CuentaBancaria("C02042026", "Juana Caldera", 200);

            //2. Depósito
            cuenta.depositar(205.50);
            System.out.println("Después del depósito: " + String.format("%.2f", cuenta.getSaldo()));

            //3. Retiro
            cuenta.retirar(200.00);
            System.out.println("Después del retiro: " + String.format("%.2f", cuenta.getSaldo()));

            cuenta.transferir(cuenta2, 500);
            System.out.println("Después de la transferencia: " + String.format("%.2f", cuenta.getSaldo()));
        }
        catch(IllegalArgumentException e){
            System.out.println("Error de validación: " + e.getMessage());
        }
    }
}
