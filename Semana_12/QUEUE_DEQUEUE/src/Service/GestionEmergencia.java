package Service;

import Model.Paciente;

import java.util.PriorityQueue;
import java.util.Queue;

public class GestionEmergencia {
    private final Queue<Paciente> pacientes = new PriorityQueue<>();

    public void ingresarPaciente(Paciente paciente){
        pacientes.offer(paciente);
    }

    public Paciente atenderPaciente(){
        return pacientes.poll();
    }
}
