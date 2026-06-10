package Modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Administracion {
    private List<Cuenta> Cuentas;

    public Administracion(){
        this.Cuentas = new ArrayList<>();
    }

    public void guardarCuenta(Cuenta cliente){
        Cuentas.add(cliente);
        System.out.println("Cuenta Guardada con exito");
    }

    public void eliminarCuenta(){
        if(!Cuentas.isEmpty()){
            String numberAccount = valoresCadena("Introduzca el numero de cuenta a eliminar: ");
            for(Cuenta c : Cuentas){
                if(c.getNumeroCuenta().equals(numberAccount)){
                    Cuentas.remove(c);
                    System.out.println("Cuenta eliminar con exito");
                }
                else{
                    System.out.println("No existe este número de cuenta");
                }
                break;
            }
        }
        else{
            System.out.println("No hay cuentas para eliminar");
        }
    }

    public void buscarCuenta(){
        if(!Cuentas.isEmpty()){
            String numberAccount = valoresCadena("Introduzca el numero de cuenta a buscar: ");
            for(Cuenta c : Cuentas){
                if(c.getNumeroCuenta().equals(numberAccount)){
                    System.out.println("Nombre del cliente: " + c.getNombre());
                    System.out.println("Numero de la cuenta: " + c.getNumeroCuenta());
                    System.out.println("Saldo de la cuenta: C$" + c.getSaldo());
                }
                else{
                    System.out.println("No existe este número de cuenta");
                }
                break;
            }
        }
        else{
            System.out.println("No hay cuentas para buscar");
        }
    }

    public void depositar(){
        if(!Cuentas.isEmpty()){
            Scanner entrada = new Scanner(System.in);
            double deposito = 0;
            String numberAccount = valoresCadena("\nIntroduzca el numero de cuenta a depositar: ");

            for(Cuenta c : Cuentas){
                if(c.getNumeroCuenta().equals(numberAccount)){
                    System.out.println("Saldo de la cuenta: " + c.getSaldo());
                    System.out.print("Introduzca la cantidad que desea depositar: ");
                    while(!entrada.hasNextDouble()){
                        System.out.println("\nDebe introducir un numero real. Intentelo de nuevo");
                        entrada.next();
                        System.out.print("\nIntroduzca la cantidad que desea depositar: ");
                    }
                    deposito = entrada.nextDouble();
                    if(deposito < 0){
                        System.out.println("No se permiten depositos negativos");
                    }
                    else{
                        c.setSaldo(deposito);
                        System.out.println("Deposito realizado con exito");
                    }
                }
                else{
                    System.out.println("No existe este número de cuenta");
                }
                break;
            }
        }
        else{
            System.out.println("No hay cuentas para depositar");
        }
    }

    public void retirar(){
        if(!Cuentas.isEmpty()){
            Scanner entrada = new Scanner(System.in);
            double retiro = 0;
            String numberAccount = valoresCadena("Introduzca el numero de cuenta a retirar: ");
            for(Cuenta c : Cuentas){
                if(c.getNumeroCuenta().equals(numberAccount)){
                    System.out.println("Saldo de la cuenta: C$" + c.getSaldo());
                    System.out.print("Introduzca la cantidad que desea retirar: ");
                    while(!entrada.hasNextDouble()){
                        System.out.println("\nDebe introducir un numero real. Intentelo de nuevo");
                        entrada.next();
                        System.out.print("\nIntroduzca la cantidad que desea depositar: ");
                    }
                    retiro = entrada.nextDouble();

                    if(retiro > c.getSaldo()){
                        System.out.println("No se puede retirar más de lo que tiene");
                    }
                    else{
                        double sal = c.getSaldo();
                        c.setSaldo(sal - retiro);
                        System.out.println("Retiro realizado con exito");
                    }
                    break;
                }
                else{
                    System.out.println("No existe este número de cuenta");
                }
            }
        }
        else{
            System.out.println("No hay cuentas para retirar");
        }
    }

    public void mostrarCuentas(){
        if(!Cuentas.isEmpty()) {
            for (Cuenta c : Cuentas) {
                System.out.println("\nNombre del cliente: " + c.getNombre());
                System.out.println("Numero de la cuenta: " + c.getNumeroCuenta());
                System.out.println("Saldo de la cuenta: C$" + c.getSaldo());
            }
        }
        else{
            System.out.println("No hay cuentas por mostrar");
        }
    }

    private static String valoresCadena(String mensaje){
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
}