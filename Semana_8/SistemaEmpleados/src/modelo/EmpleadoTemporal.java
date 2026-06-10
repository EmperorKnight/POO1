package modelo;

public class EmpleadoTemporal extends Empleado{
    private final int diasTrabajados;
    private final double salarioPorDia;

    public EmpleadoTemporal(String nombre, int diasTrabajados, double salarioPorDia) {
        super(nombre);
        this.diasTrabajados = diasTrabajados;
        this.salarioPorDia = salarioPorDia;
    }

    @Override
    public double calcularSalario(){
        return salarioPorDia *  diasTrabajados;
    }
}
