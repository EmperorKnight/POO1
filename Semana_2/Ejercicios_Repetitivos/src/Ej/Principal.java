package Ej;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        while (true) {
            System.out.println("\n----- Incisos disponibles -----");
            System.out.println("1) El simulador de simulación");
            System.out.println("2) Análisis de datos de sensores");
            System.out.println("3) Generador de patrones faciales simples");
            System.out.println("4) Procesamiento de colecciones");
            System.out.println("5) El algoritmo de optimización de búsqueda");
            System.out.println("6) Salir");
            System.out.print("\nIntroduzca el indice del ejercicio: ");
            while (!entrada.hasNextInt()) {
                System.out.println("Debe introducir un numero real. Intentelo de nuevo");
                entrada.next();
                System.out.print("\nIntroduzca el indice del ejercicio: ");
            }
            int indice = entrada.nextInt();

            if (indice == 1) {
                Inciso_1 in1 = new Inciso_1();
                in1.inci1();
            } else if (indice == 2) {
                Inciso_2 in2 = new Inciso_2();
                in2.inci2();
            } else if (indice == 3) {
                Inciso_3 in3 = new Inciso_3();
                in3.inci3();
            } else if (indice == 4) {
                Inciso_4 in4 = new Inciso_4();
                in4.inci4();
            } else if (indice == 5) {
                Inciso_5 in5 = new Inciso_5();
                in5.inci5();
            } else if (indice == 6) {
                System.out.println("Salida del programa con exito");
                System.exit(0);
            } else {
                System.out.println("Elija una de las 6 opciones disponibles");
            }
        }
    }
}
