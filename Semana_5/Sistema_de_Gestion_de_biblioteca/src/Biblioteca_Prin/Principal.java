package Biblioteca_Prin;

import Biblioteca_Modelo.*;
import Biblioteca_Servicios.Servicio_Prestamo;

import java.util.Scanner;

public class Principal {

    public static String entradasCadenas(String mensaje){
        Scanner entrada = new Scanner(System.in);
        String devolver = null;

        while (devolver == null) {
            System.out.print(mensaje);
            devolver = entrada.nextLine();
        }

        return devolver;
    }

    public static void main(String[] args) {
        Servicio_Prestamo service = new Servicio_Prestamo();
        Scanner entrada = new Scanner(System.in);
        String opcion;

        do {
            System.out.println("Desea realizar un prestamo o devolver un libro?");
            System.out.println("1 = Realizar Prestamo");
            System.out.println("2 = Procesar Devolucion");
            System.out.println("3 = Salir");
            System.out.print("\nIntroduzca su decision: ");
            opcion = entrada.nextLine();

            switch (opcion) {
                case "1":
                    String titulo = entradasCadenas("\nIntroduzca el titulo del libro: ");
                    String autor = entradasCadenas("\nIntroduzca el nombre del autor: ");

                    String nombre = entradasCadenas("\nIntroduzca su nombre: ");
                    String correo = entradasCadenas("\nIntroduzca su correo: ");

                    Libro libro1 = new Libro(190, titulo, autor);
                    Usuario usuario1 = new Usuario(90, nombre, correo);
                    Prestamo prestamo = new Prestamo(123, usuario1, libro1);
                    System.out.println(" ");
                    service.procesarPrestamo(prestamo);
                    System.out.println(" ");
                    break;

                case "2":
                    String titulo1 = entradasCadenas("\nIntroduzca el titulo del libro: ");
                    String autor1 = entradasCadenas("\nIntroduzca el nombre del autor: ");

                    String nombre1 = entradasCadenas("\nIntroduzca su nombre: ");
                    String correo1 = entradasCadenas("\nIntroduzca su correo: ");

                    Libro libro2 = new Libro(134, titulo1, autor1);
                    Usuario usuario2 = new Usuario(23, nombre1, correo1);
                    Prestamo prestamo1 = new Prestamo(10012, usuario2, libro2);
                    System.out.println(" ");
                    service.procesarDevolucion(prestamo1);
                    System.out.println(" ");
                    break;

                case "3":
                    System.out.println("Salida del sistema de la biblioteca con exito");
                    break;

                default:
                    System.out.println(" ");
                    System.out.println("Opcion no valida");
                    System.out.println(" ");
                    break;
            }
        }while(!opcion.equals("3"));
    }
}
