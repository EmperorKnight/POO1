package Modelo;

import java.time.LocalDate;
import java.time.LocalTime;

public class Movimientos {
    private LocalDate fecha;
    private LocalTime hora;
    private CuentaBancaria cuenta;
    private int destino;
    private String tipo;
    private double dinero;

    public Movimientos(CuentaBancaria cuenta, String tipo, double dinero, int destino){
        this.cuenta = cuenta;
        this.tipo = tipo;
        this.fecha = LocalDate.now();
        this.hora = LocalTime.now();
        this.dinero = dinero;
        this.destino= destino;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public CuentaBancaria getCuenta() {
        return cuenta;
    }

    public String getTipo() {
        return tipo;
    }

    public double getDinero() {
        return dinero;
    }

    public int getDestino(){return destino;}

    public String salida(Movimientos m){
        String sintaxis;
        sintaxis = switch(m.getTipo()){
            case "Deposito" -> "Nombre del usuario: " + m.getCuenta().getNombre()
                    + "\nNumero de la cuenta: " + m.getCuenta().getNumeroCuenta()
                    + "\nFecha de la accion: " + m.getFecha()
                    + "\nHora de la accion: " + m.getHora()
                    + "\nTipo de accion: " + m.getTipo()
                    + "\nCantidad depositada: C$" + m.getDinero();

            case "Retiro" -> "Nombre del usuario: " + m.getCuenta().getNombre()
                    + "\nNumero de la cuenta: " + m.getCuenta().getNumeroCuenta()
                    + "\nFecha de la accion: " + m.getFecha()
                    + "\nHora de la accion: " + m.getHora()
                    + "\nTipo de accion: " + m.getTipo()
                    + "\nCantidad retirada: C$" + m.getDinero();

            case "Transferencia" -> "Nombre del usuario: " + m.getCuenta().getNombre()
                    + "\nNumero de la cuenta: " + m.getCuenta().getNumeroCuenta()
                    + "\nNumero de la cuenta destino: " + m.getDestino()
                    + "\nFecha de la accion: " + m.getFecha()
                    + "\nHora de la accion: " + m.getHora()
                    + "\nTipo de accion: " + m.getTipo()
                    + "\nCantidad transferida: C$" + m.getDinero();

            case "Transferido" ->"Nombre del usuario: " + m.getCuenta().getNombre()
                    + "\nNumero de la cuenta: " + m.getCuenta().getNumeroCuenta()
                    + "\nNumero de la cuenta origen: " + m.getDestino()
                    + "\nFecha de la accion: " + m.getFecha()
                    + "\nHora de la accion: " + m.getHora()
                    + "\nTipo de accion: " + m.getTipo()
                    + "\nCantidad recibida: C$" + m.getDinero();

            default -> null;
        };
        return sintaxis;
    }
}
