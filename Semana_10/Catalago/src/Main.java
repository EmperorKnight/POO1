import java.util.List;

//import modelo.DispositivoElectronico;
//import modelo.Smartphone;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Scanner;
//
public class Main {
    public static void main(String[] args) {
        List<Integer> nums = List.of(1, 2, 3);
        nums.add(4);
        System.out.println(nums);
//        try(Scanner sc = new Scanner(System.in)) {
//            List<DispositivoElectronico> inventario = new ArrayList<>();
//            boolean continuar = true;
//
//            while (continuar) {
//                mostrarMenu();
//                String opcion = sc.nextLine().trim();
//
//                try{
//                    DispositivoElectronico nuevo = switch(opcion){
//                        case "1" -> crearSmartphone(sc);
//                        case "0" -> {continuar = false; yield null;}
//                        default -> throw new IllegalArgumentException("OPCION INVALIDA");
//                    };
//
//                    if(nuevo != null){
//                        inventario.add(nuevo);
//                        System.out.println("Dispositivo agregado");
//                    }
//                }
//                catch(Exception e){
//                    System.out.println(e.getMessage());
//                }
//            }
//        }
//    }
//
//    private static DispositivoElectronico crearSmartphone(Scanner sc) {
//        String nombre = sc.nextLine();
//        double precio = sc.nextDouble();
//        String categoria = sc.nextLine();
//        int mesesGarantias = sc.nextInt();
//        String sistemaOperativo = sc.nextLine();
//        int almacenamientoGB = sc.nextInt();
//        return new Smartphone(precio, nombre, categoria, mesesGarantias, almacenamientoGB, sistemaOperativo);
//    }
//
//    private static void mostrarMenu(){
//        System.out.println("Selecciona una opcion: ");
//        System.out.println("1. Agregar un Smartphone");
//        System.out.println("0. Finalizar y ver Reporte");
//        System.out.println("Opcion: ");
    }
}




