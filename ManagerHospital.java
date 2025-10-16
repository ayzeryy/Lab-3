import java.util.ArrayList;

public class ManagerHospital {
    private ArrayList<TrabajadorMedico> trabajadores;
    private ArrayList<CitaMedica> citas;
    private int contadorEmpleados;
    private int contadorCitas;

    public ManagerHospital() {
        this.trabajadores = new ArrayList<>();
        this.citas = new ArrayList<>();
        this.contadorEmpleados = 1;
        this.contadorCitas = 1;
    }

    private String generarIdEmpleado() {
        return String.format("EMP%03d", contadorEmpleados++);
    }

    private String generarIdCita() {
        return String.format("CITA%03d", contadorCitas++);
    }

    public void agregarTrabajador(TrabajadorMedico trabajador) {
        trabajadores.add(trabajador);
        System.out.println("✓ Trabajador agregado exitosamente: " + trabajador.getNombreCompleto());
    }

    public TrabajadorMedico buscarTrabajador(String idEmpleado) {
        for (TrabajadorMedico trabajador : trabajadores) {
            if (trabajador.getIdEmpleado().equals(idEmpleado)) {
                return trabajador;
            }
        }
        return null;
    }

    public boolean crearCita(String nombrePaciente, String idTrabajador, String fecha, 
                            String hora, String tipoCita) {
        TrabajadorMedico trabajador = buscarTrabajador(idTrabajador);
        
        if (trabajador == null) {
            System.out.println("✗ Error: Trabajador no encontrado");
            return false;
        }

        if (detectarConflictos(idTrabajador, fecha, hora)) {
            System.out.println(" Error: El trabajador ya tiene una cita a esa hora");
            return false;
        }

        String idCita = generarIdCita();
        CitaMedica nuevaCita = new CitaMedica(idCita, nombrePaciente, trabajador, fecha, hora, tipoCita);
        citas.add(nuevaCita);
        System.out.println("✓ Cita creada exitosamente: " + idCita);
        return true;
    }

    public boolean reagendarCita(String idCita, String nuevaFecha, String nuevaHora) {
        CitaMedica cita = buscarCita(idCita);
        
        if (cita == null) {
            System.out.println("✗ Error: Cita no encontrada");
            return false;
        }

        String idTrabajador = cita.getTrabajador().getIdEmpleado();
        if (detectarConflictos(idTrabajador, nuevaFecha, nuevaHora)) {
            System.out.println(" Error: El trabajador ya tiene una cita a esa hora");
            return false;
        }

        cita.setFecha(nuevaFecha);
        cita.setHora(nuevaHora);
        System.out.println("✓ Cita reagendada exitosamente: " + idCita);
        return true;
    }

    public CitaMedica buscarCita(String idCita) {
        for (CitaMedica cita : citas) {
            if (cita.getIdCita().equals(idCita)) {
                return cita;
            }
        }
        return null;
    }

    public boolean detectarConflictos(String idTrabajador, String fecha, String hora) {
        for (CitaMedica cita : citas) {
            if (cita.getTrabajador().getIdEmpleado().equals(idTrabajador) &&
                cita.getFecha().equals(fecha) &&
                cita.getHora().equals(hora)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<TrabajadorMedico> getTrabajadores() {
        return trabajadores;
    }

    public ArrayList<CitaMedica> getCitas() {
        return citas;
    }
}