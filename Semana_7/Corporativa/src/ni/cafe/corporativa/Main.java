package ni.cafe.corporativa;

import ni.cafe.corporativa.modelo.ProductorCafe;
import ni.cafe.corporativa.servicio.ControlCalidad;
import ni.cafe.corporativa.servicio.Cooperativa;
import ni.cafe.corporativa.servicio.Exportadora;

public class Main {
    public static void main(String[] args) {
        // Creacion de colaboradores
        ProductorCafe alex = new ProductorCafe("Alex Fonseca", "Rivas, Rivas");
        ControlCalidad calidad = new ControlCalidad(80.0);
        Exportadora europa = new Exportadora("Hamburgo, Alemania");

        Cooperativa solCafe = new Cooperativa("SOL Cafe R.L.", calidad, europa);

        // Ejecución de flujo de colaboradores
        solCafe.gestionarLote(alex, 65.0);
        System.out.println("---");
        solCafe.gestionarLote(alex, 30.0);
    }
}