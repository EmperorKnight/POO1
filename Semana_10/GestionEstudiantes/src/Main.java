import modelo.Estudiante;
import modelo.UniversidadRepository;
import service.UniversidadService;

import java.util.List;
import java.util.Map;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        UniversidadRepository repository = new UniversidadRepository();
        UniversidadService service = new UniversidadService();

        List<Estudiante> estudiantes = repository.obtenerEstudiantes();

        // FILTER
        System.out.println("=== MEJORES ESTUDIANTES ===");
        service.obtenerMejoresEstudiantes(estudiantes).forEach(System.out::println);

        // MAP
        System.out.println("=== NOMBRES ===");
        List<String> nombres = service.obtenerNombres(estudiantes);
        nombres.forEach(System.out::println);

        // SORTED
        System.out.println("=== Ordenados por promedio ===");
        service.obtenerPorPromedio(estudiantes).forEach(System.out::println);

        // Grouping BY
        System.out.println("=== Agrupados por Edad ===");
        Map<String, List<Estudiante>> grupos = service.agruparPorEdad(estudiantes);

        grupos.forEach((grupo, lista) ->{
            System.out.println(grupo + ":");
            lista.forEach(System.out::println);
        });

        // FLATMAP
        System.out.println("=== Habilidades ===");
        Set<String> habilidades = service.obtenerHabilidades(estudiantes);
        habilidades.forEach(System.out::println);

        // Reduce
        System.out.println("=== Promedio General ===");
        double promedio = service.calcularPromedioGeneral(estudiantes);
        System.out.println(promedio);
    }
}