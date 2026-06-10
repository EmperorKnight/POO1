package Modelo;

import java.util.Scanner;

public class Main {
    private static int validarEntero(String mensaje){
        Scanner entrada = new Scanner(System.in);
        int numero;

        System.out.print(mensaje);
        while(!entrada.hasNextInt()){
            System.out.println("Debe introducir un numero real. Intentelo de nuevo");
            entrada.next();
            System.out.print(mensaje);
        }
        numero = entrada.nextInt();

        return numero;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Acciones action = new Acciones();

        String decision, usuario;
        int numero, deposito, retiro, transferencia, destino, origen, conteoCuentas = 0;

        do{
            System.out.println("======= Bienvenido al banco BAC =======");
            System.out.println("1 = Crear Cuenta");
            System.out.println("2 = Depositar dinero");
            System.out.println("3 = Retirar dinero");
            System.out.println("4 = Transferir dinero");
            System.out.println("5 = Mostrar historial de movimiento de una cuenta");
            System.out.println("6 = Mostrar todas las cuentas");
            System.out.println("7 = Salir");
            System.out.print("\nIntroduzca su decision: ");
            decision = entrada.nextLine();

            switch(decision){
                case "1":
                    System.out.print("\nIntroduzca su nombre: ");
                    usuario = entrada.nextLine();
                    CuentaBancaria cuenta = new CuentaBancaria(usuario);
                    action.guardarCuenta(cuenta);
                    conteoCuentas += 1;
                    break;

                case "2":
                    if(conteoCuentas > 0) {
                        numero = validarEntero("\nIntroduzca el numero de cuenta a depositar: ");
                        if(action.buscarCuenta(numero) != null) {
                            deposito = validarEntero("Introduzca la cantidad de dinero que depositara: ");
                            action.depositar(deposito, numero);
                        }
                    }
                    else {
                        System.out.println("No hay cuentas disponibles para depositar");
                    }
                    break;

                case "3":
                    if(conteoCuentas > 0) {
                        numero = validarEntero("\nIntroduzca el numero de cuenta a retirar: ");
                        if(action.buscarCuenta(numero) != null) {
                            retiro = validarEntero("Introduzca la cantidad de dinero a retirar: ");
                            action.retirar(retiro, numero);
                        }
                    }
                    else {
                        System.out.println("No hay cuentas disponibles para realizar retiros");
                    }
                    break;

                case "4":
                    if(conteoCuentas >= 2) {
                        origen = validarEntero("\nIntroduzca su numero de cuenta: ");
                        destino = validarEntero("Introduzca el numero de cuenta a transferir: ");
                        if(action.buscarCuenta(origen) != null && action.buscarCuenta(destino) != null){
                            transferencia = validarEntero("Introduzca la cantidad que desea transferir: ");
                            action.transferir(transferencia, destino, origen);
                        }
                    }

                    if(conteoCuentas < 2){
                        System.out.println("No hay cuentas suficientes para realizar una transferencia");
                    }

                    break;

                case "5":
                    if(conteoCuentas > 0) {
                        numero = validarEntero("\nIntroduzca el numero de cuenta: ");
                        if(action.buscarCuenta(numero) != null) {
                            if(!action.mostrarHistorial(numero)){
                                System.out.println("Esta cuenta no a hecho ninguna acción");
                            }
                        }
                    }
                    else{
                        System.out.println("No hay cuentas para verificar su historial de acciones");
                    }
                    break;

                case "6":
                    action.mostrarCuentas();
                    break;

                case "7":
                    System.out.println("Salida del programa con exito");
                    break;

                default:
                    System.out.println("Debe introducir una de las opciones disponibles");
                    break;
            }
        }while(!decision.equals("7"));
    }
}