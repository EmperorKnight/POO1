import Modelo.*;

public class Main {
    public static void main(String[] args) {
        Materiales libro = new Libro("Sofia en el pais de las maravillas", "Desconocido", 900, 2000, "100");
        Materiales revista = new Revista("Sara Fashion", 2000, "120", 23, "Agosto");

        System.out.println("el libro esta " + (libro.isDisponibilidad() ? "Disponible" : "No disponible"));
        System.out.println("la revista esta " + (revista.isDisponibilidad() ?  "Disponible" : "No disponible"));
        System.out.println(" ");

        libro.prestar("Sofia en el pais de las maravillas");
        System.out.println(" ");
        revista.prestar("Sara Fashion");
        System.out.println(" ");
        System.out.println("el libro esta " + (libro.isDisponibilidad() ? "Disponible" : "No disponible"));
        System.out.println("la revista esta " + (revista.isDisponibilidad() ?  "Disponible" : "No disponible"));

        System.out.println(" ");
        libro.devolver("Sofia en el pais de las maravillas");
        revista.devolver("Sara Fashion");
        System.out.println("el libro esta " + (libro.isDisponibilidad() ? "Disponible" : "No disponible"));
        System.out.println("la revista esta " + (revista.isDisponibilidad() ?  "Disponible" : "No disponible"));

        System.out.println(" ");
        double lib = libro.aplicarMulta(10);
        double res = revista.aplicarMulta(10);
        System.out.println("Cantidad a pagar por retraso por el libro: " + lib);
        System.out.println("Cantidad a pagar por el revista: " + res);
    }
}
