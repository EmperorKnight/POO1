package exercise;

//5. Validador de complejidad de contraseñas
//Un sistema de seguridad debe clasificar contraseñas.
//        Reglas:
//        • Si tiene < 8 caracteres: “Insegura”.
//        • Si tiene >= 8 caracteres y al menos un número: “Moderada”.
//        • Si tiene >= 8, un número y una mayúscula: “Fuerte”

import java.util.Scanner;

public class Ejercicio_5 {

    public static int verificar(String mensaje){
        int contadornum = 0, contadorMayus = 0;

        for (int i = 0; i < mensaje.length(); i++) {
            char c = mensaje.charAt(i);

            if (Character.isDigit(c)) {
                contadornum += 1;
            }

            if(Character.isUpperCase(c)){
                contadorMayus += 1;
            }

            if(contadornum == 1 && contadorMayus == 1){
                break;
            }
        }

        if (contadornum >= 1 && contadorMayus >= 1){
            return 2;
        }
        else if(contadornum >= 1){
            return 1;
        }
        return 0;
    }

    public void exercise_5(){
        Scanner entrada = new Scanner(System.in);

        System.out.print("\nIntroduzca una contraseña random: ");
        String password = entrada.nextLine();

        int size = password.length();
        int valor = verificar(password);

        if(size < 8){
            System.out.println("La contraseña que introdujo es Insegura");
        }

        if(size >= 8 && valor == 1){
            System.out.println("La contraseña que introdujo es Moderada");
        }
        else if(size >= 8 && valor == 2){
            System.out.println("La contraseña que introdujo es Fuerte");
        }
        else{
            System.out.println("La contraseña que introdujo es Insegura");
        }
    }
}
