package ni.cafe.corporativa.servicio;

import ni.cafe.corporativa.modelo.LoteCafe;

public class Exportadora {
    private String destino;

    public Exportadora(String destino){
        this.destino = destino;
    }

    // PASO DE MENSAJE
    // procesarExportacion es un mensaje que espera un lote validado
    public void procesarExportacion(LoteCafe lote){
        System.out.println("Exportando lote: " + lote.pesoKg() + " kg de " +
                lote.variedad() + " hacia " + destino);
    }
}