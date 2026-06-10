package Registro;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SistemaRegistro {
    // Ejemplo de JAVA
    /*
    Solicitar mediante Scanner el nombre del estudiante
    y su año de nacimiento
    */

    public static void main(String[] args){

        //Configuración inicial
        Scanner entrada = new Scanner(System.in);
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("---------- Registro ----------");
        System.out.println("------------------------------");

        //Entrada
        System.out.println("Ingrese el nombre: ");
        String nombre = entrada.nextLine();

        System.out.println("Ingrese la fecha de nacimiento: ");
        String fecha = entrada.nextLine();
        LocalDate fechaDeNacimiento = LocalDate.parse(fecha, formatoFecha);

        System.out.println("-------------------------------");
        System.out.println("Nombre: " + nombre);
        System.out.println("Fecha de nacimiento: " + fechaDeNacimiento.format(formatoFecha));
    }
}