package app;

import Model.Cliente;
import Model.Paciente;
import Model.Pedido;
import Service.GestionCocina;
import Service.GestionEmergencia;
import Service.GestorFilaBanco;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        System.out.println("Ingresa una opcion: ");
        opcion = sc.nextInt();
        switch(opcion){
            case 1:
                System.out.println("LinkedList - Atencion Cliente");
                gestionarFilaBanco();
                break;

            case 2:
                System.out.println("Priority Queue - Sala de emergencia");
                gestionarEmergencia();
                break;

            case 3:
                System.out.println("ArrayDeque - Gestion de pedido");
                gestionarCocina();
                break;
        }
    }

    private static void gestionarFilaBanco(){
        var gestor = new GestorFilaBanco();

        gestor.registrar(new Cliente("Junior", "Retiro"));
        gestor.registrar(new Cliente("Axel", "Prestamo"));
        gestor.registrar(new Cliente("Claudio", "Deposito"));
        gestor.registrar(new Cliente("Manuel", "Pago"));

        System.out.println("Atendiendo: " + gestor.atenderCliente());
        System.out.println("Pendientes: " + gestor.totalPendiente());
    }

    private static void gestionarEmergencia(){
        var emergencias = new GestionEmergencia();

        emergencias.ingresarPaciente(new Paciente("Manuel", 1));
        emergencias.ingresarPaciente(new Paciente("Eddy", 3));
        emergencias.ingresarPaciente(new Paciente("Carlos", 2));

        System.out.println("Paciente atendido: " + emergencias.atenderPaciente());
    }

    private static void gestionarCocina(){
        var cocina = new GestionCocina();

        cocina.recibirPedidos(new Pedido(1, "Pollo asado"));
        cocina.recibirPedidos(new Pedido(2, "Telefono Samsung"));
        cocina.recibirPedidos(new Pedido(3, "Aguacate"));
        cocina.recibirPedidos(new Pedido(4, "Banano"));

        System.out.println("Preoarando pedido: " + cocina.prepararPedido());
    }
}
