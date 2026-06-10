package ni.cafe.corporativa.servicio;

import ni.cafe.corporativa.modelo.LoteCafe;
import ni.cafe.corporativa.modelo.ResultadoCalidad;

public class ControlCalidad {
    private double puntajeMinimo;

    public ControlCalidad(double puntajeMinimo){
        this.puntajeMinimo = puntajeMinimo;
    }

    // PASO DE MENSAJE
    // recibe un LoteCafe y responde con un ResultadoCalidad
    public ResultadoCalidad evaluar(LoteCafe lote){
        System.out.println("Evaluado calidad del lote de " + lote.finca() + " ....");
        // Simulación de control de calidad
        boolean aprueba = lote.pesoKg() >= 50 && Double.parseDouble(lote.altitudMsnm()) > 1000;
        return aprueba ? ResultadoCalidad.APROBADO : ResultadoCalidad.RECHAZADO;
    }
}