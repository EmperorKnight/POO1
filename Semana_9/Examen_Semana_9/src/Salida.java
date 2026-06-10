import Modelo.*;

public class Salida {
    public static void main(String[] args) {
        EnvioGeneral envio1 = new EnvioEstandar(Estado.EXPRESS, "90", "Jorge Picado", 5, 9, Estado.NOENTREGADO);
        EnvioGeneral envio2 = new EnvioNacionalPrioritario(Estado.FRAGIL, 80, "101", "Luis Gaitan", 5, 10, Estado.NOENTREGADO);
        EnvioGeneral envio3 = new EnvioInternacional("Ucrania", "111", "Mildred Zomorra", 11, 8, Estado.NOENTREGADO);

        envio1.imprimir();
        System.out.println(" ");
        envio2.imprimir();
        System.out.println(" ");
        envio3.imprimir();
    }
}
