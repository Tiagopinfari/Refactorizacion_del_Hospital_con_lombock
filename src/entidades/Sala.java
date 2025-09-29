package entidades;

import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString(exclude = "departamento")
@Builder
public class Sala implements Serializable {
    private final String numero;
    private final String tipo;
    private final Departamento departamento;
    @Builder.Default
    private final List<Cita> citas = new ArrayList<>();

    public void addCita(Cita cita) {
        this.citas.add(cita);
    }

}
