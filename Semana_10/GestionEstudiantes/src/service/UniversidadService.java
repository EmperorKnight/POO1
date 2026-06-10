package service;

import modelo.Estudiante;
import repository.GestionEstudiantes;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class UniversidadService implements GestionEstudiantes {
    @Override
    public List<Estudiante> obtenerMejoresEstudiantes(List<Estudiante> estudiantes) {
        return estudiantes.stream()
                .filter(e -> e.getPromedio() > 90)
                .toList();
    }

    @Override
    public List<String> obtenerNombres(List<Estudiante> estudiantes) {
        return estudiantes.stream()
                .map(Estudiante::getNombre)
                .toList();
    }

    @Override
    public List<Estudiante> obtenerPorPromedio(List<Estudiante> estudiantes) {
        return estudiantes.stream()
                .sorted(Comparator.comparing(Estudiante::getPromedio).reversed())
                .toList();
    }

    @Override
    public Map<String, List<Estudiante>> agruparPorEdad(List<Estudiante> estudiantes) {
        return estudiantes.stream()
                .collect(
                        Collectors.groupingBy(
                                e -> e.getEdad() < 21 ? "Jovenes" : "Adultos"
                        )
                );
    }

    @Override
    public Set<String> obtenerHabilidades(List<Estudiante> estudiantes) {
        return estudiantes.stream()
                .flatMap(e -> e.getHabilidades().stream())
                        .collect(Collectors.toSet());
    }

    @Override
    public double calcularPromedioGeneral(List<Estudiante> estudiantes) {
        return estudiantes.stream()
                .mapToDouble(Estudiante::getPromedio)
                .average()
                .orElse(0);
    }
}
