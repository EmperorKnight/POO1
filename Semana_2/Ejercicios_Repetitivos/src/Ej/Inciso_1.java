package Ej;

import java.util.Scanner;

public class Inciso_1 {
    public void inci1() {
        Scanner entrada = new Scanner(System.in);
        int pinSaber = 2345;
        int PIN;
        int intentos = 0;

        System.out.println("\n----- Bienvenido al cajero automático -----");
        do {
            intentos += 1;
            System.out.print("\nIntroduzca el PIN para acceder: ");
            while(!entrada.hasNextInt()){
                System.out.println("Debe introducir un numero real. Intentelo de nuevo");
                entrada.next();
                System.out.print("\nIntroduzca el PIN para acceder: ");
            }
            PIN = entrada.nextInt();

            if(intentos < 3){
                System.out.println("Intento mal hecho. Intentelo de nuevo");
            }
            else if(intentos == 3){
                System.out.println("Fin de los intentos");
                break;
            }
        }while(PIN != pinSaber);

        if (intentos<3){
            System.out.println("\nBienvenido a su cuenta");
        }
    }
}
