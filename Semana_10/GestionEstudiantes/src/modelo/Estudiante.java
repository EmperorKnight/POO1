package modelo;

import java.util.Set;

public class Estudiante extends Persona{
    private final Set<String> habilidades;
    private final double promedio;

    public Estudiante(Long id, String nombre, int edad,
                      Set<String> habilidades, double promedio) {
        super(id, nombre, edad);
        this.habilidades = habilidades;
        this.promedio = promedio;
    }

    public Set<String> getHabilidades() {
        return habilidades;
    }

    public double getPromedio() {
        return promedio;
    }

    @Override
    public String obtenerPerfil() {
        return getNombre() + " tiene promedio " + promedio;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "id=" + getId() +
                ", nombre='" + getNombre() + '\'' +
                ", edad=" + getEdad() +
                "habilidades=" + habilidades +
                ", promedio=" + promedio +
                '}';
    }
}
