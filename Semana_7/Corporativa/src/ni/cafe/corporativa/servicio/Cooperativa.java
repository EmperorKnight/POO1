package ni.cafe.corporativa.servicio;

import ni.cafe.corporativa.modelo.LoteCafe;
import ni.cafe.corporativa.modelo.ProductorCafe;
import ni.cafe.corporativa.modelo.ResultadoCalidad;

public class Cooperativa {
    private String nombre;
    private ControlCalidad control;
    private Exportadora exportadora;

    public Cooperativa(String nombre, ControlCalidad control, Exportadora exportadora) {
        this.nombre = nombre;
        this.control = control;
        this.exportadora = exportadora;
    }

    // COLABORACION
    // coordina mensajes entre objetos sin conocer su implementación
    public void gestionarLote(ProductorCafe productor, double kg){
        System.out.println(nombre + " recibe solicitud de " + productor.getNombre());
        // 1. Mensaje al productor
        LoteCafe lote = productor.entregarLote(kg);

        // 2. Mensaje al control de calidad
        ResultadoCalidad resultado = control.evaluar(lote);

        // 3. Decision y posible mensaje a exportadora
        if(resultado == ResultadoCalidad.APROBADO){
            System.out.println("Lote aprobado. Notificando a exportadora");
            exportadora.procesarExportacion(lote);
        }
        else{
            System.out.println("Lote no cumple estandares");
        }
    }
}