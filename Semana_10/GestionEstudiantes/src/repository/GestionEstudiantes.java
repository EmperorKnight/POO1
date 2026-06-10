package repository;

import modelo.Estudiante;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface GestionEstudiantes {
    List<Estudiante> obtenerMejoresEstudiantes(List<Estudiante> estudiantes);
    List<String> obtenerNombres(List<Estudiante> estudiantes);
    List<Estudiante> obtenerPorPromedio(List<Estudiante> estudiantes);
    Map<String, List<Estudiante>> agruparPorEdad(List<Estudiante> estudiantes);
    Set<String> obtenerHabilidades(List<Estudiante> estudiantes);
    double calcularPromedioGeneral(List<Estudiante> estudiantes);
}
