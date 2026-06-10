package Modelo;

import java.util.ArrayList;
import java.util.List;

public class Acciones {
    private List<CuentaBancaria> cuentas;
    private List<Movimientos> historial;

    public Acciones(){
        this.cuentas = new ArrayList<>();
        this.historial = new ArrayList<>();
    }

    public CuentaBancaria buscarCuenta(int numberAccount){
        if(!cuentas.isEmpty()){
            for(CuentaBancaria c : cuentas){
                if(c.getNumeroCuenta() == numberAccount){
                    return c;
                }
            }
            System.out.println("Esta cuenta no esta registrada");
        }
        else{
            System.out.println("No hay cuentas disponibles");
        }
        return null;
    }

    public void depositar(double monto, int numberAccount){
        CuentaBancaria encontrado = buscarCuenta(numberAccount);
        if(encontrado != null) {
            double saldo = encontrado.getSaldo();
            if (monto > 0) {
                saldo += monto;
                encontrado.setSaldo(saldo);
                Movimientos m = new Movimientos(encontrado, "Deposito", monto, 0);
                guardarMovimiento(m);
                System.out.println("Depósito realizado correctamente.");
            } else {
                System.out.println("El monto a depositar debe ser mayor que cero.");
            }
        }
    }

    public void retirar(double monto, int numberAccount){
        CuentaBancaria encontrado = buscarCuenta(numberAccount);
        if(encontrado != null) {
            double saldo = encontrado.getSaldo();
            if (monto <= 0) {
                System.out.println("El monto a retirar debe ser mayor que cero.");
            } else if (monto > encontrado.getSaldo()) {
                System.out.println("No hay saldo suficiente para realizar el retiro.");
            } else {
                saldo -= monto;
                encontrado.setSaldo(saldo);
                Movimientos m = new Movimientos(encontrado, "Retiro", monto, 0);
                guardarMovimiento(m);
                System.out.println("Retiro realizado correctamente.");
            }
        }
    }

    public void transferir(double monto, int numberDestino, int numberOrigen){
        CuentaBancaria destino = buscarCuenta(numberDestino);
        CuentaBancaria origen = buscarCuenta(numberOrigen);
        if(destino != null && origen != null) {
            double saldoD = destino.getSaldo();
            double saldoO = origen.getSaldo();
            if (monto <= 0) {
                System.out.println("El monto a transferir debe ser mayor que cero.");
            }
            else if (monto <= saldoO){
                saldoO -= monto;
                saldoD += monto;
                destino.setSaldo(saldoD);
                origen.setSaldo(saldoO);
                Movimientos m = new Movimientos(origen, "Transferencia", monto, destino.getNumeroCuenta());
                Movimientos m2 = new Movimientos(destino, "Transferido", monto, origen.getNumeroCuenta());
                guardarMovimiento(m);
                guardarMovimiento(m2);
                System.out.println("Transferencia realizada correctamente.");
            }
            else {
                System.out.println("No hay saldo suficiente para realizar la transferencia.");

            }
        }
    }

    public void guardarCuenta(CuentaBancaria cuenta){
        cuentas.add(cuenta);
        System.out.println("Cuenta agregada con exito");
    }

    public void guardarMovimiento(Movimientos m){
        historial.add(m);
    }

    public void mostrarCuentas(){
        if(!cuentas.isEmpty()){
            for(CuentaBancaria c : cuentas){
                System.out.println("\nNombre: " + c.getNombre());
                System.out.println("Numero de la cuenta: " + c.getNumeroCuenta());
                System.out.println("Saldo en la cuenta: C$" + c.getSaldo());
            }
            System.out.println(" ");
        }
        else{
            System.out.println("No hay cuentas que mostrar");
        }
    }

    public boolean mostrarHistorial(int number){
        if(!historial.isEmpty()){
            String salida;
            for(Movimientos m : historial){
                if(m.getCuenta().getNumeroCuenta() == number){
                    salida = m.salida(m);
                    System.out.println("\n" + salida + "\n");
                }
            }
            return true;
        }
        System.out.println("vacio");
        return false;
    }
}