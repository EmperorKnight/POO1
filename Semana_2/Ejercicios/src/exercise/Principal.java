package exercise;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        while (true){
            System.out.println("\n----- Ejercicios disponibles -----");
            System.out.println("1) El dilema del inventario");
            System.out.println("2) Validador de fechas");
            System.out.println("3) Mejoras a la sentencia switch");
            System.out.println("4) El patrón de estrategia");
            System.out.println("5) Validador de complejidad de contraseña");
            System.out.println("6) Salir");
            System.out.print("\nIntroduzca el indice del ejercicio: ");
            while(!entrada.hasNextInt()){
                System.out.println("Debe introducir un numero real. Intentelo de nuevo");
                entrada.next();
                System.out.print("\nIntroduzca el indice del ejercicio: ");
            }
            int indice = entrada.nextInt();

            if(indice == 1){
                Ejercicio_1 ex1 = new Ejercicio_1();
                ex1.exercise1();
            }
            else if(indice == 2){
                Ejercicio_2 ex2 = new Ejercicio_2();
                ex2.exercise_2();
            }
            else if(indice == 3){
                Ejercicio_3 ex3 = new Ejercicio_3();
                ex3.exercise_3();
            }
            else if(indice == 4){
                Ejercicio_4 ex4 = new Ejercicio_4();
                ex4.exercise_4();
            }
            else if(indice == 5){
                Ejercicio_5 ex5 = new Ejercicio_5();
                ex5.exercise_5();
            }
            else if (indice == 6){
                System.out.println("Salida del programa con exito");
                System.exit(0);
            }
            else{
                System.out.println("Elija una de las 6 opciones disponibles");
            }
        }
    }
}