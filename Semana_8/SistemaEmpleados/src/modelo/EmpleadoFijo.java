package modelo;

public class EmpleadoFijo extends Empleado{
    private final double salarioMensual;

    //Contructor
    public EmpleadoFijo(String nombre, double salarioMensual){
        super(nombre);
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double calcularSalario(){
        return salarioMensual;
    }
}
