package Calculadora;

import java.util.Scanner;

public class CalculadoraBasica {
    public static void main(String[] args) {

        // Radio de un circulo
        Scanner entrada = new Scanner(System.in);
        System.out.println("--- Cálculos Matemáticos ---");
        System.out.print("Ingrese el radio del circulo: ");
        double radio = entrada.nextDouble();

        double area = Math.PI * Math.pow(radio, 2);

        System.out.println("\nEl área del círculo es: " + area + " cm");
    }
}
