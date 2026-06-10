package modelo;

import java.util.List;
import java.util.Set;

public class UniversidadRepository {
    public List<Estudiante> obtenerEstudiantes(){
        return List.of(
                new Estudiante(
                        1L,
                        "Ana",
                        22,
                        Set.of("Java", "SQL", "Docker"),
                        89.5
                ),
                new Estudiante(
                        2L,
                        "Juana",
                        20,
                        Set.of("Java", "HTML", "CSS"),
                        90
                ),
                new Estudiante(
                        3L,
                        "Juan",
                        18,
                        Set.of("C#", "SQL", "Docker"),
                        85
                ),
                new Estudiante(
                        1L,
                        "José",
                        23,
                        Set.of("Java", "SQL", "Docker"),
                        100
                )
        );
    }
}
