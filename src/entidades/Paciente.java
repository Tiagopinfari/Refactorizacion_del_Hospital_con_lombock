package entidades;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@ToString(exclude = {"historiaClinica", "citas"})
@SuperBuilder
public class Paciente extends Persona{
    private final HistoriaClinica historiaClinica = HistoriaClinica.builder().build();
    private Hospital hospital;
    @Builder.Default
    private final List<Cita> citas = new ArrayList<>();
    private String telefono;
    private String direccion;



    public void addCita(Cita cita) {
        this.citas.add(cita);
    }

    public void setHospital(Hospital hospital) {
        if (this.hospital != hospital) {
            if (this.hospital != null) {
                this.hospital.getInternalPacientes().remove(this);
            }
            this.hospital = hospital;
            if (hospital != null) {
                hospital.getInternalPacientes().add(this);
            }
        }
    }
}