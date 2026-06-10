package exercise;

//3. Mejora a la sentencia Switch
//Tradicionalmente, switch se usaba para valores constantes. Convierta un switch tradicional
//que asigna un valor a una variable en una Switch Expression que devuelva el valor
//directamente.

import java.util.Scanner;

public class Ejercicio_3 {
    public void exercise_3() {

        Scanner entrada = new Scanner(System.in);
        int dia;

        System.out.print("\nIntroduzca un dia en numero: ");
        while (!entrada.hasNextInt()) {
            System.out.println("Debe introducir un numero real. intentelo de nuevo");
            entrada.next();
            System.out.print("\nIntroduzca un dia en numero: ");
        }
        dia = entrada.nextInt();

        String nombreDia = switch (dia) {
            case 1 -> "El dia es Lunes";
            case 2 -> "El dia es Martes";
            case 3 -> "El dia es Miércoles";
            case 4 -> "El dia es Jueves";
            case 5 -> "El dia es Viernes";
            case 6 -> "El dia es Sabado";
            case 7 -> "El dia es Domingo";
            default -> "Desconocido";
        };

        System.out.println(nombreDia);

    }
}
