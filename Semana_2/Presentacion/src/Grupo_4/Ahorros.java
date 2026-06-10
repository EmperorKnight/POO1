package Grupo_4;

import java.util.Scanner;

public class Ahorros {

    //La funcion verificar se encarga de verificar que el valor introducido por el usuario sea un numero real
    public static double verificar(String mensaje){
        Scanner entrada1 = new Scanner(System.in);
        double monto;

        System.out.print("Introduzca el " + mensaje + ": ");

        //Bucle encargado de repetir las veces necesarios que introduzca un numero real
        while(!entrada1.hasNextDouble()){
            System.out.println("\nDebe introducir un numero real. Intentelo de nuevo");
            entrada1.next();
            System.out.print("Introduzca el " + mensaje + ": ");
        }

        monto = entrada1.nextDouble();
        return monto;
    }

    //La funcion tabla esta encargada de las operaciones de calculos asi como la operacion de construir la tabla
    public static void tabla(double monto, double interes){
        double interesMes = (interes/100)/12;
        double montoIntermedio;

        System.out.printf("\n%-5s %-15s %-18s %-20s%n",
                "Mes", "Monto Inicial", "Interés Mensual", "Monto Final");

        System.out.println("---------------------------------------------------------------------");

        for(int i = 0; i < 12; i++){
            montoIntermedio = (monto * interesMes) + monto;

            System.out.printf("%-7d %-15.2f %-18.6f %-20.2f%n",
                    (i+1), monto, interesMes, montoIntermedio);

            monto = montoIntermedio;
        }

        System.out.println("---------------------------------------------------------------------");
        System.out.printf("Monto acumulado: C$%.2f%n", monto);
    }

    public static void main(String[] args) {
        double montoInicial;
        double interes;

        // Finalmente se llaman las anteriores funciones a main
        montoInicial = verificar("monto mensual");
        interes = verificar("interes compuesto");

        tabla(montoInicial, interes);
    }
}