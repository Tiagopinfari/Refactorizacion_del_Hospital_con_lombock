package entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
@ToString(exclude="citas")
@SuperBuilder
public class Medico extends Persona implements Serializable {
    private Departamento departamento;
    private final Matricula matricula;
    private final EspecialidadMedica especialidad;
    @Builder.Default
    private final List<Cita> citas = new ArrayList<>();

    public void addCita(Cita cita) {
        this.citas.add(cita);
    }
    public void setDepartamento(Departamento departamento) {
        if (this.departamento != departamento) {
            this.departamento = departamento;
        }
    }
}
