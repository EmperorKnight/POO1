package Modelo;

import java.time.LocalDate;

public class Saldo {
    private double monto;
    private LocalDate ultimaRecargar;

    public Saldo(double monto) {
        this.monto = monto;
        this.ultimaRecargar = LocalDate.now();
    }

    public void aumentar(double monto){
        this.monto += monto;
        this.ultimaRecargar = LocalDate.now();
    }

    public boolean disminuir(double monto){
        if(this.monto >= monto){
            this.monto -= monto;
            return true;
        }
        return false;
    }

    public double getMonto(){
        return monto;
    }

}
