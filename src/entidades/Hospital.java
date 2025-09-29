package entidades;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
@Data
@Builder
@ToString(exclude = {"departamentos", "pacientes"})
public class Hospital implements Serializable{
    private final String nombre;
    private final String direccion;
    private final String telefono;
    @Builder.Default
    private final List<Departamento> departamentos = new ArrayList<>();
    @Builder.Default
    private final List<Paciente> pacientes = new ArrayList<>();

    public void agregarDepartamento(Departamento departamento) {
        if (departamento != null && !departamentos.contains(departamento)) {
            departamentos.add(departamento);
            departamento.setHospital(this);
        }
    }
    public void agregarPaciente(Paciente paciente){
        if(paciente != null && !pacientes.contains(paciente)){
            pacientes.add(paciente);
            paciente.setHospital(this);
        }
    }
    public List<Paciente> getInternalPacientes() {
        return pacientes;
    }
}