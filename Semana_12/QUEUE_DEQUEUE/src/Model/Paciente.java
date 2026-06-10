package Model;

public record Paciente(String nombre, int prioridad) implements Comparable<Paciente> {
    @Override
    public int compareTo(Paciente otro){
        return Integer.compare(this.prioridad, otro.prioridad);
    }
}
