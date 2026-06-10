package modelo;

public class EmpleadoPorHoras extends Empleado{
    private final int horasTrabajadas;
    private final double salarioPorHora;

    public EmpleadoPorHoras(String nombre, double salarioPorHora, int horasTrabajadas){
        super(nombre);
        this.salarioPorHora = salarioPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSalario(){
        return horasTrabajadas * salarioPorHora;
    }
}
