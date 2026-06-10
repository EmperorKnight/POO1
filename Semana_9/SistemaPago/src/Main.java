import Modelo.*;

public class Main {
    public static void main(String[] args) {
        AccionesGenerales efectivo = new Efectivo(500, 3000);
        AccionesGenerales tarjeta = new Tarjeta("Jorge", 1200, "---4567", "Mastercard");

        efectivo.descripcion();
        tarjeta.descripcion();
    }
}
