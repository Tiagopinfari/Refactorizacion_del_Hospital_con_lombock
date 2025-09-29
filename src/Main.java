import entidades.*;

import java.io.PrintStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            Hospital hospital = inicializarHospital();
            List<Medico> medicos = crearMedicos(hospital);
            List<Paciente> pacientes = registrarPacientes(hospital);
            CitaManager citaManager = CitaManager.builder().build();
            programarCitas(citaManager, medicos, pacientes, hospital);
            mostrarInformacionCompleta(hospital, citaManager);
            probarPersistencia(citaManager, pacientes, medicos, hospital);
            ejecutarPruebasValidacion(citaManager, medicos, pacientes, hospital);
            mostrarEstadisticasFinales(hospital);
            System.out.println("\n===== SISTEMA EJECUTADO EXITOSAMENTE =====");
        } catch (Exception var5) {
            Exception e = var5;
            System.err.println("Error en el sistema: " + e.getMessage());
            e.printStackTrace();
        }
    }
    private static Hospital inicializarHospital(){
        //Crear hospital
        System.out.println("Inicializando hospital y departamentos...");
        Hospital hospital = Hospital.builder()
                .nombre("Hospital Central")
                .direccion("Av. Libertador 123")
                .telefono("011-4567-8901")
                .build();

        //Crear Especialidades
        Departamento cardiologia = Departamento.builder()
                .nombre("Cardiología")
                .especialidad(EspecialidadMedica.CARDIOLOGIA)
                .build();
        Departamento pediatria = Departamento.builder()
                .nombre("Pediatría")
                .especialidad(EspecialidadMedica.PEDIATRIA)
                .build();
        Departamento traumatologia = Departamento.builder()
                .nombre("Traumatología")
                .especialidad(EspecialidadMedica.TRAUMATOLOGIA)
                .build();
        hospital.agregarDepartamento(cardiologia);
        hospital.agregarDepartamento(pediatria);
        hospital.agregarDepartamento(traumatologia);

        //Crear salas por departamento
        crearSalasPorDepartamento(pediatria, cardiologia, traumatologia);
        System.out.println("Hospital inicializado con " + hospital.getDepartamentos().size() + " departamentos\n");
        return hospital;
    }
    private static void crearSalasPorDepartamento(Departamento cardiologia, Departamento pediatria, Departamento traumatologia) {
        cardiologia.crearSala("CARD-101", "Consultorio");
        cardiologia.crearSala("CARD-102", "Quirófano");
        pediatria.crearSala("PED-201", "Consultorio");
        traumatologia.crearSala("TRAUMA-301", "Emergencias");
    }

    private static List<Medico> crearMedicos(Hospital hospital) {
        System.out.println("Registrando médicos especialistas...");
        List<Medico> medicos = new ArrayList();
        Medico cardiologo = Medico.builder()
                .nombre("Carlos")
                .apellido("González")
                .dni("12345678")
                .fechaNacimiento(LocalDate.of(1975, 5, 15))
                .tipoSangre(TipoSangre.A_POSITIVO)
                .especialidad(EspecialidadMedica.CARDIOLOGIA)
                .build();
        Medico pediatra = Medico.builder()
                .nombre("Ana")
                .apellido("Martínez")
                .dni("23456789")
                .fechaNacimiento(LocalDate.of(1980, 8, 22))
                .tipoSangre(TipoSangre.O_NEGATIVO)
                .especialidad(EspecialidadMedica.PEDIATRIA)
                .build();
        Medico traumatologo = Medico.builder()
                .nombre("Luis")
                .apellido("Rodríguez")
                .dni("34567890")
                .fechaNacimiento(LocalDate.of(1978, 3, 10))
                .tipoSangre(TipoSangre.B_POSITIVO)
                .especialidad(EspecialidadMedica.TRAUMATOLOGIA)
                .build();
        Iterator var5 = hospital.getDepartamentos().iterator();

        while(var5.hasNext()) {
            Departamento dep = (Departamento)var5.next();
            switch (dep.getEspecialidad()) {
                case CARDIOLOGIA:
                    dep.agregarMedico(cardiologo);
                    medicos.add(cardiologo);
                    break;
                case PEDIATRIA:
                    dep.agregarMedico(pediatra);
                    medicos.add(pediatra);
                    break;
                case TRAUMATOLOGIA:
                    dep.agregarMedico(traumatologo);
                    medicos.add(traumatologo);
            }
        }

        System.out.println("Registrados " + medicos.size() + " médicos especialistas\n");
        return medicos;
    }
    private static List<Paciente> registrarPacientes(Hospital hospital) {
        System.out.println("Registrando pacientes...");
        List<Paciente> pacientes = new ArrayList();
        Paciente pacienteCardiaco = Paciente.builder()
                .nombre("María")
                .apellido("López")
                .dni("11111111")
                .fechaNacimiento(LocalDate.of(1985, 12, 5))
                .tipoSangre(TipoSangre.A_POSITIVO)
                .telefono("011-1111-1111")
                .direccion("Calle Falsa 123")
                .build();
        Paciente pacientePediatrico = Paciente.builder()
                .nombre("Pedro")
                .apellido("García")
                .dni("11111111")
                .fechaNacimiento(LocalDate.of(2010, 6, 15))
                .tipoSangre(TipoSangre.O_POSITIVO)
                .telefono("011-2222-2222")
                .direccion("Av. Siempreviva 456")
                .build();
        Paciente pacienteTraumatologico = Paciente.builder()
                .nombre("Elena")
                .apellido("Fernández")
                .dni("33333333")
                .fechaNacimiento(LocalDate.of(1992, 9, 28))
                .tipoSangre(TipoSangre.AB_NEGATIVO)
                .telefono("011-3333-3333")
                .direccion("Belgrano 789")
                .build();
        hospital.agregarPaciente(pacienteCardiaco);
        hospital.agregarPaciente(pacientePediatrico);
        hospital.agregarPaciente(pacienteTraumatologico);
        pacientes.add(pacienteCardiaco);
        pacientes.add(pacientePediatrico);
        pacientes.add(pacienteTraumatologico);
        configurarHistoriasClinicas(pacienteCardiaco, pacientePediatrico, pacienteTraumatologico);
        System.out.println("Registrados " + pacientes.size() + " pacientes con historias clínicas\n");
        return pacientes;
    }
    private static void configurarHistoriasClinicas(Paciente pacienteCardiaco, Paciente pacientePediatrico, Paciente pacienteTraumatologico) {
        pacienteCardiaco.getHistoriaClinica().agregarDiagnostico("Hipertensión arterial");
        pacienteCardiaco.getHistoriaClinica().agregarTratamiento("Enalapril 10mg");
        pacienteCardiaco.getHistoriaClinica().agregarAlergia("Penicilina");
        pacientePediatrico.getHistoriaClinica().agregarDiagnostico("Control pediátrico rutinario");
        pacientePediatrico.getHistoriaClinica().agregarTratamiento("Vacunas al día");
        pacienteTraumatologico.getHistoriaClinica().agregarDiagnostico("Fractura de muñeca");
        pacienteTraumatologico.getHistoriaClinica().agregarTratamiento("Inmovilización y fisioterapia");
        pacienteTraumatologico.getHistoriaClinica().agregarAlergia("Ibuprofeno");
    }
    private static void programarCitas(CitaManager citaManager, List<Medico> medicos, List<Paciente> pacientes, Hospital hospital) throws CitaException {
        System.out.println("Programando citas médicas...");
        Map<EspecialidadMedica, Sala> salasPorEspecialidad = obtenerSalasPorEspecialidad(hospital);
        LocalDateTime fechaBase = LocalDateTime.now().plusDays(1L);
        Cita citaCardiologica = citaManager.programarCita((Paciente)pacientes.get(0), obtenerMedicoPorEspecialidad(medicos, EspecialidadMedica.CARDIOLOGIA), (Sala)salasPorEspecialidad.get(EspecialidadMedica.CARDIOLOGIA), fechaBase.withHour(10).withMinute(0), new BigDecimal("150000.00"));
        citaCardiologica.setObservaciones("Paciente con antecedentes de hipertensión");
        citaCardiologica.setEstado(EstadoCita.COMPLETADA);
        Cita citaPediatrica = citaManager.programarCita((Paciente)pacientes.get(1), obtenerMedicoPorEspecialidad(medicos, EspecialidadMedica.PEDIATRIA), (Sala)salasPorEspecialidad.get(EspecialidadMedica.PEDIATRIA), fechaBase.plusDays(1L).withHour(14).withMinute(30), new BigDecimal("80000.00"));
        citaPediatrica.setObservaciones("Control de rutina - vacunas");
        citaPediatrica.setEstado(EstadoCita.EN_CURSO);
        Cita citaTraumatologica = citaManager.programarCita((Paciente)pacientes.get(2), obtenerMedicoPorEspecialidad(medicos, EspecialidadMedica.TRAUMATOLOGIA), (Sala)salasPorEspecialidad.get(EspecialidadMedica.TRAUMATOLOGIA), fechaBase.plusDays(2L).withHour(9).withMinute(15), new BigDecimal("120000.00"));
        citaTraumatologica.setEstado(EstadoCita.NO_ASISTIO);
        citaTraumatologica.setObservaciones("Seguimiento post-fractura");
        System.out.println("Programadas 3 citas médicas exitosamente\n");
    }
    private static Map<EspecialidadMedica, Sala> obtenerSalasPorEspecialidad(Hospital hospital) {
        Map<EspecialidadMedica, Sala> salasPorEspecialidad = new HashMap();
        Iterator var2 = hospital.getDepartamentos().iterator();

        while(var2.hasNext()) {
            Departamento dep = (Departamento)var2.next();
            if (!dep.getSalas().isEmpty()) {
                salasPorEspecialidad.put(dep.getEspecialidad(), (Sala)dep.getSalas().get(0));
            }
        }

        return salasPorEspecialidad;
    }

    private static Medico obtenerMedicoPorEspecialidad(List<Medico> medicos, EspecialidadMedica especialidad) {
        return (Medico)medicos.stream().filter((medico) -> {
            return medico.getEspecialidad() == especialidad;
        }).findFirst().orElse((Medico) null);
    }

    private static void mostrarInformacionCompleta(Hospital hospital, CitaManager citaManager) {
        mostrarInformacionHospital(hospital);
        mostrarDepartamentosYPersonal(hospital);
        mostrarPacientesEHistorias(hospital);
        mostrarCitasProgramadas(hospital, citaManager);
    }

    private static void mostrarInformacionHospital(Hospital hospital) {
        System.out.println("===== INFORMACIÓN DEL HOSPITAL =====");
        System.out.println(hospital);
        System.out.println("Departamentos: " + hospital.getDepartamentos().size());
        System.out.println("Pacientes registrados: " + hospital.getPacientes().size());
        System.out.println();
    }

    private static void mostrarDepartamentosYPersonal(Hospital hospital) {
        System.out.println("===== DEPARTAMENTOS Y PERSONAL =====");
        Iterator var1 = hospital.getDepartamentos().iterator();

        while(var1.hasNext()) {
            Departamento dep = (Departamento)var1.next();
            System.out.println(dep);
            System.out.println("  Médicos (" + dep.getMedicos().size() + "):");
            Iterator var3 = dep.getMedicos().iterator();

            while(var3.hasNext()) {
                Medico medico = (Medico)var3.next();
                System.out.println("    " + String.valueOf(medico));
            }

            System.out.println("  Salas (" + dep.getSalas().size() + "):");
            var3 = dep.getSalas().iterator();

            while(var3.hasNext()) {
                Sala sala = (Sala)var3.next();
                System.out.println("    " + String.valueOf(sala));
            }

            System.out.println();
        }

    }

    private static void mostrarPacientesEHistorias(Hospital hospital) {
        System.out.println("===== PACIENTES E HISTORIAS CLÍNICAS =====");

        for(Iterator var1 = hospital.getPacientes().iterator(); var1.hasNext(); System.out.println()) {
            Paciente paciente = (Paciente)var1.next();
            System.out.println(paciente);
            HistoriaClinica historia = paciente.getHistoriaClinica();
            PrintStream var10000 = System.out;
            String var10001 = historia.getNumeroHistoria();
            var10000.println("  Historia: " + var10001 + " | Edad: " + paciente.getEdad() + " años");
            if (!historia.getDiagnosticos().isEmpty()) {
                System.out.println("  Diagnósticos: " + String.valueOf(historia.getDiagnosticos()));
            }

            if (!historia.getTratamientos().isEmpty()) {
                System.out.println("  Tratamientos: " + String.valueOf(historia.getTratamientos()));
            }

            if (!historia.getAlergias().isEmpty()) {
                System.out.println("  Alergias: " + String.valueOf(historia.getAlergias()));
            }
        }

    }

    private static void mostrarCitasProgramadas(Hospital hospital, CitaManager citaManager) {
        System.out.println("===== CITAS PROGRAMADAS =====");
        Iterator var2 = hospital.getPacientes().iterator();

        while(true) {
            Paciente paciente;
            List citasPaciente;
            do {
                if (!var2.hasNext()) {
                    return;
                }

                paciente = (Paciente)var2.next();
                citasPaciente = citaManager.getCitasPorPaciente(paciente);
            } while(citasPaciente.isEmpty());

            System.out.println("Citas de " + paciente.getNombreCompleto() + ":");
            Iterator var5 = citasPaciente.iterator();

            while(var5.hasNext()) {
                Cita cita = (Cita)var5.next();
                System.out.println("  " + String.valueOf(cita));
                if (!cita.getObservaciones().isEmpty()) {
                    System.out.println("    Observaciones: " + cita.getObservaciones());
                }
            }

            System.out.println();
        }
    }

    private static void probarPersistencia(CitaManager citaManager, List<Paciente> pacientes, List<Medico> medicos, Hospital hospital) {
        System.out.println("===== PRUEBA DE PERSISTENCIA =====");

        try {
            String archivo = "citas_hospital.csv";
            citaManager.guardarCitas(archivo);
            System.out.println("✓ Citas guardadas en " + archivo);
            CitaManager nuevoCitaManager = CitaManager.builder().build();
            Map<String, Paciente> pacientesMap = crearMapaPacientes(pacientes);
            Map<String, Medico> medicosMap = crearMapaMedicos(medicos);
            Map<String, Sala> salasMap = crearMapaSalas(hospital);
            //nuevoCitaManager.cargarCitas(archivo, pacientes, medicosMap, salasMap);
            nuevoCitaManager.cargarCitas(archivo, pacientesMap, medicosMap, salasMap);
            System.out.println("✓ Citas cargadas exitosamente desde archivo");
            int totalCitasCargadas = 0;

            Paciente paciente;
            for(Iterator var10 = pacientes.iterator(); var10.hasNext(); totalCitasCargadas += nuevoCitaManager.getCitasPorPaciente(paciente).size()) {
                paciente = (Paciente)var10.next();
                totalCitasCargadas ++;
            }

            System.out.println("✓ Total de citas cargadas: " + totalCitasCargadas);
        } catch (Exception var12) {
            Exception e = var12;
            System.err.println("✗ Error en persistencia: " + e.getMessage());
        }

        System.out.println();
    }

    private static Map<String, Paciente> crearMapaPacientes(List<Paciente> pacientes) {
        Map<String, Paciente> mapa = new HashMap();
        Iterator var2 = pacientes.iterator();

        while(var2.hasNext()) {
            Paciente p = (Paciente)var2.next();
            mapa.put(p.getDni(), p);
        }

        return mapa;
    }

    private static Map<String, Medico> crearMapaMedicos(List<Medico> medicos) {
        Map<String, Medico> mapa = new HashMap();
        Iterator var2 = medicos.iterator();

        while(var2.hasNext()) {
            Medico m = (Medico)var2.next();
            mapa.put(m.getDni(), m);
        }

        return mapa;
    }

    private static Map<String, Sala> crearMapaSalas(Hospital hospital) {
        Map<String, Sala> mapa = new HashMap();
        Iterator var2 = hospital.getDepartamentos().iterator();

        while(var2.hasNext()) {
            Departamento dep = (Departamento)var2.next();
            Iterator var4 = dep.getSalas().iterator();

            while(var4.hasNext()) {
                Sala sala = (Sala)var4.next();
                mapa.put(sala.getNumero(), sala);
            }
        }

        return mapa;
    }

    private static void ejecutarPruebasValidacion(CitaManager citaManager, List<Medico> medicos, List<Paciente> pacientes, Hospital hospital) {
        System.out.println("===== PRUEBAS DE VALIDACIÓN =====");
        Paciente pacientePrueba = (Paciente)pacientes.get(0);
        Medico medicoPrueba = (Medico)medicos.get(0);
        Sala salaPrueba = (Sala)((Departamento)hospital.getDepartamentos().get(0)).getSalas().get(0);
        probarValidacionFechaPasado(citaManager, pacientePrueba, medicoPrueba, salaPrueba);
        probarValidacionCostoNegativo(citaManager, pacientePrueba, medicoPrueba, salaPrueba);
        probarValidacionEspecialidadIncompatible(citaManager, pacientePrueba, medicos, hospital);
        System.out.println();
    }

    private static void probarValidacionFechaPasado(CitaManager citaManager, Paciente paciente, Medico medico, Sala sala) {
        try {
            citaManager.programarCita(paciente, medico, sala, LocalDateTime.of(2020, 1, 1, 10, 0), new BigDecimal("100000.00"));
            System.out.println("✗ ERROR: Se permitió cita en el pasado");
        } catch (CitaException var5) {
            CitaException e = var5;
            System.out.println("✓ Validación fecha pasado: " + e.getMessage());
        }

    }

    private static void probarValidacionCostoNegativo(CitaManager citaManager, Paciente paciente, Medico medico, Sala sala) {
        try {
            citaManager.programarCita(paciente, medico, sala, LocalDateTime.of(2025, 3, 1, 10, 0), new BigDecimal("-50000.00"));
            System.out.println("✗ ERROR: Se permitió costo negativo");
        } catch (CitaException var5) {
            CitaException e = var5;
            System.out.println("✓ Validación costo negativo: " + e.getMessage());
        }

    }

    private static void probarValidacionEspecialidadIncompatible(CitaManager citaManager, Paciente paciente, List<Medico> medicos, Hospital hospital) {
        try {
            Medico cardiologo = obtenerMedicoPorEspecialidad(medicos, EspecialidadMedica.CARDIOLOGIA);
            Sala salaPediatria = obtenerSalaPorEspecialidad(hospital, EspecialidadMedica.PEDIATRIA);
            citaManager.programarCita(paciente, cardiologo, salaPediatria, LocalDateTime.of(2025, 3, 1, 10, 0), new BigDecimal("100000.00"));
            System.out.println("✗ ERROR: Se permitió especialidad incompatible");
        } catch (CitaException var6) {
            CitaException e = var6;
            System.out.println("✓ Validación especialidad incompatible: " + e.getMessage());
        }

    }

    private static Sala obtenerSalaPorEspecialidad(Hospital hospital, EspecialidadMedica especialidad) {
        return (Sala)hospital.getDepartamentos().stream().filter((dep) -> dep.getEspecialidad() == especialidad).flatMap((dep) -> dep.getSalas().stream()).findFirst().orElse((Sala) null);
    }

    private static void mostrarEstadisticasFinales(Hospital hospital) {
        System.out.println("===== ESTADÍSTICAS FINALES =====");
        int totalDepartamentos = hospital.getDepartamentos().size();
        int totalPacientes = hospital.getPacientes().size();
        int totalMedicos = hospital.getDepartamentos().stream().mapToInt((dep) -> {
            return dep.getMedicos().size();
        }).sum();
        int totalSalas = hospital.getDepartamentos().stream().mapToInt((dep) -> {
            return dep.getSalas().size();
        }).sum();
        System.out.println("Departamentos: " + totalDepartamentos);
        System.out.println("Médicos: " + totalMedicos);
        System.out.println("Salas: " + totalSalas);
        System.out.println("Pacientes: " + totalPacientes);
        mostrarDistribucionTipoSangre(hospital);
        mostrarDistribucionEspecialidades(hospital);
    }

    private static void mostrarDistribucionTipoSangre(Hospital hospital) {
        System.out.println("\nDistribución por tipo de sangre:");
        Map<TipoSangre, Integer> distribucion = new HashMap<>();
        for (Paciente paciente : hospital.getPacientes()) {
            TipoSangre tipo = paciente.getTipoSangre();
            if (tipo != null) {
                distribucion.put(tipo, distribucion.getOrDefault(tipo, 0) + 1);
            }
        }

        distribucion.entrySet().stream()
                .sorted(Map.Entry.<TipoSangre, Integer>comparingByValue(Comparator.reverseOrder()))
                .forEach(entry -> {
                    System.out.println("  " + entry.getKey().getDescripcion() + ": " + entry.getValue());
                });
    }

    private static void mostrarDistribucionEspecialidades(Hospital hospital) {
        System.out.println("\nDistribución por especialidad:");
        Iterator var1 = hospital.getDepartamentos().iterator();

        while(var1.hasNext()) {
            Departamento dep = (Departamento)var1.next();
            PrintStream var10000 = System.out;
            String var10001 = dep.getEspecialidad().getDescripcion();
            var10000.println("  " + var10001 + ": " + dep.getMedicos().size() + " médicos, " + dep.getSalas().size() + " salas");
        }
    }
}