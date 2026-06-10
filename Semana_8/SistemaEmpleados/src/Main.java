import modelo.Empleado;
import modelo.EmpleadoFijo;
import modelo.EmpleadoPorHoras;
import modelo.EmpleadoTemporal;

public class Main {
    public static void main(String[] args) {
        //Polifomorfismo
        Empleado empleado1 = new EmpleadoFijo("Juan", 2500);
        Empleado empleado2 = new EmpleadoPorHoras("Sebastian", 5, 5000);
        Empleado empleado3 = new EmpleadoTemporal("Joshua", 6, 7000);

        //Mostrar información
        empleado1.fichaEmpleado();
        System.out.println("------------");
        empleado2.fichaEmpleado();
        System.out.println("------------");
        empleado3.fichaEmpleado();
        System.out.println("------------");
        System.out.println("Cantidad de empleados: " + Empleado.getTotalEmpleados());

    }
}
