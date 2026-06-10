package exercise;

//1. El dilema del Inventario
//Un sistema de logística debe decidir el método de envío.
//        • Regla A: Si el peso es > 50kg y la distancia > 100km, usar “Transporte pesado”.
//        • Regla B: Si el peso es < 50kg pero el producto es “Frágil”, usar “Envío Premium”.
//        • Regla C: Si el peso es < 10kg y la distancia < 20km, usar “Dron”

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_1 {

    public void exercise1(){
        Scanner entrada1 = new Scanner(System.in);
        Scanner entrada2 = new Scanner(System.in);
        Scanner entrada3 = new Scanner(System.in);

        double peso, distancia;
        String clasificacion;

        System.out.print("\nIntroduzca el peso del envio: ");
        while (!entrada1.hasNextDouble()) {
            System.out.println("Debe introducir un numero real. intentelo de nuevo");
            entrada1.next();
            System.out.print("\nIntroduzca el peso del envio: ");
        }
        peso = entrada1.nextDouble();

        System.out.print("Introduzca la distancia a recorrer: ");
        while (!entrada2.hasNextDouble()) {
            System.out.println("Debe introducir un numero real. intentelo de nuevo");
            entrada2.next();
            System.out.print("\nIntroduzca la distancia a recorrer: ");
        }
        distancia = entrada2.nextDouble();

        if (peso > 50 && distancia >= 20) {
            System.out.println("\nPara este envio se debe hacer uso del Transporte pesado");
        }
        else if (peso >= 10 && peso < 50) {
            while (true) {
                System.out.print("\nEl producto es frágil? (Si o No): ");
                clasificacion = entrada3.nextLine().toLowerCase(Locale.ROOT);
                if (clasificacion.equals("si")) {
                    System.out.println("\nPara este envio se debe hacer uso del Envio Premium");
                    break;
                }
                else if (clasificacion.equals("no")) {
                    System.out.println("\nSolucionelo usted mismo");
                    break;
                }
                else {
                    System.out.println("\nSolo hay dos opciones");
                }
            }
        }
        else if (peso < 10 && distancia < 20) {
            System.out.println("\nPara este envio se debe hacer uso de un Dron");
        }

        Principal.main(null);
    }
}
