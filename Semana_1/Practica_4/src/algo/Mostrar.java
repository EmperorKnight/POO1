package algo;

import java.time.LocalDate;
import java.util.Scanner;

public class Mostrar {
    public static void main(String[] args) {
        // Pedir al usuario un numero, sacarle la raiz cuadrada y mostrar la fecha de hoy

        Scanner entrada = new Scanner(System.in);
        double numero;
        double resultadoRaiz;
        LocalDate Fecha = LocalDate.now();

        System.out.println("--- Raiz cuadrada y fecha ---");
        System.out.print("Introduzca un numero: ");
        numero = entrada.nextInt();

        resultadoRaiz = Math.sqrt(numero);

        System.out.println("\n------- RESULTADOS -------");
        System.out.println("La raiz cuadrada de tu numero es: " + resultadoRaiz);
        System.out.println("La fecha de hoy es: " + Fecha);
    }
}