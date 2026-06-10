package Ej;

import java.util.Scanner;

public class Inciso_3 {
    public void inci3() {
        Scanner entrada = new Scanner(System.in);
        int tamanio;

        System.out.print("\nIntroduzca el tamaño del rombo: ");
        while(!entrada.hasNextInt()){
            System.out.println("Debe introducir un numero real. Intentelo de nuevo");
            entrada.next();
            System.out.print("\nIntroduzca el tamaño del rombo: ");
        }
        tamanio = entrada.nextInt();

        //PARTE SUPERIOR
        int tamanio1 = tamanio;
        int anterior1 = 1;
        for(int i = 0; i < tamanio; i++){
            System.out.print(" ".repeat(tamanio1));
            System.out.println("*".repeat(anterior1));
            anterior1 += 2;
            tamanio1 -= 1;
        }

//        int anterior2 = interAnterior;
//        int tamanio2 = interTamanio;
//        for(int j = 0; j < tamanio; j++){
//            System.out.print(" ".repeat(tamanio2));
//            System.out.println("*".repeat(anterior2));
//            tamanio2 += 1;
//            anterior2 -= 2;
//        }
    }
}
