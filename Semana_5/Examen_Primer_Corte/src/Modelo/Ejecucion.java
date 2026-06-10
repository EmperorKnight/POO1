package Modelo;

import java.util.Scanner;

public class Ejecucion {

    public static String valoresCadena(String mensaje){
        Scanner entrada = new Scanner(System.in);
        String variable;

        while (true) {
            System.out.print(mensaje);
            variable = entrada.nextLine();
            if (variable.isEmpty()) {
                System.out.println("No puede dejar este campo vacio. Intentelo de nuevo");
            }
            else{
                break;
            }
        }

        return variable;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Administracion admin = new Administracion();
        String numeroCuenta, opcion;

        do{
            System.out.println("\n========== Bienvenido al Banco LAFISE ==========");
            System.out.println("1 = Crear una nueva cuenta");
            System.out.println("2 = Buscar cuenta");
            System.out.println("3 = Eliminar cuenta");
            System.out.println("4 = Depositar dinero");
            System.out.println("5 = Retirar dinero");
            System.out.println("6 = Mostrar todas las cuentas");
            System.out.println("7 = Salir");
            System.out.print("Introduzca su decisión: ");
            opcion = entrada.nextLine();

            switch(opcion){
                case "1":
                    String nombre = valoresCadena("Introduzca su nombre: ");
                    numeroCuenta = valoresCadena("Introduzca su numero de cuenta: ");
                    Cuenta cliente = new Cuenta(nombre, numeroCuenta);
                    admin.guardarCuenta(cliente);
                    break;

                case "2":
                    admin.buscarCuenta();
                    break;

                case "3":
                    admin.eliminarCuenta();
                    break;

                case "4":
                    admin.depositar();
                    break;

                case "5":
                    admin.retirar();
                    break;

                case "6":
                    admin.mostrarCuentas();
                    break;

                case "7":
                    System.out.println("Salida del programa con exito");
                    break;

                default:
                    System.out.println("No hay esta opcion disponible");
                    break;
            }
        }while(!opcion.equals("7"));
    }
}
