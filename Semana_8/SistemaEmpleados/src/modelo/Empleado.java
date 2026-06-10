package modelo;

public abstract class Empleado {
    private static int totalEmpleados = 0;
    protected  String nombre;

    public Empleado(String nombre){
        this.nombre = nombre;
        //Incrementar contador
        totalEmpleados++;
    }

    // Metodo abstracto
    public abstract double calcularSalario();

    public void fichaEmpleado(){
        System.out.println("Empleado: " + nombre);
        System.out.println("Salario: " + calcularSalario());
    }

    public static int getTotalEmpleados(){
        return totalEmpleados;
    }
}
