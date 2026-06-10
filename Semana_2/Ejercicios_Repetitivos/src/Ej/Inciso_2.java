package Ej;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Inciso_2 {
    public void inci2() {
        Scanner entrada = new Scanner(System.in);
        double temperatura = 0, max, min;
        List<Double> temperaturas = new ArrayList<>();

        System.out.println("----- Bienvenido al termometro -----");
        while (temperatura != -999){
            System.out.print("Introduzca una temperatura: ");
            while(!entrada.hasNextDouble()){
                System.out.println("Debe introducir un numero real. Intentelo de nuevo\n");
                entrada.next();
                System.out.print("Introduzca una temperatura: ");
            }
            temperatura = entrada.nextDouble();
            if (temperatura != -999){
                temperaturas.add(temperatura);
            }
        }

        double promedio, total = 0;
        for(double i : temperaturas){
            if(i != -999) {
                total += i;
            }
        }

        promedio = total / temperaturas.size();
        max = Collections.max(temperaturas);
        min = Collections.min(temperaturas);

        System.out.println("\nLa temperatura promedio es de: " + promedio + " grado celsius");
        System.out.println("La maxima temperatura es de: " + max + " grado celsius");
        System.out.println("La minima temperatura es de: " + min + " grado celsius");

    }
}
