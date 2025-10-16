public class CitaMedica {
    private String idCita;
    private String nombrePaciente;
    private TrabajadorMedico trabajadorAsignado;
    private String fecha;
    private String hora;
    private String tipoCita;
    private String estado;
    private String historialCambios;

    public CitaMedica(String idCita, String nombrePaciente, TrabajadorMedico trabajadorAsignado,
                     String fecha, String hora, String tipoCita) {
        this.idCita = idCita;
        this.nombrePaciente = nombrePaciente;
        this.trabajadorAsignado = trabajadorAsignado;
        this.fecha = fecha;
        this.hora = hora;
        this.tipoCita = tipoCita;
        this.estado = "PROGRAMADA";
        this.historialCambios = "Cita creada el " + fecha + " a las " + hora;
    }

    public void reagendar(String nuevaFecha, String nuevaHora) {
        String cambioAnterior = "De " + this.fecha + " " + this.hora;
        this.fecha = nuevaFecha;
        this.hora = nuevaHora;
        this.estado = "REAGENDADA";
        this.historialCambios += "\nReagendada: " + cambioAnterior + " -> " + nuevaFecha + " " + nuevaHora;
    }

    public void cambiarEstado(String nuevoEstado) {
        String estadoAnterior = this.estado;
        this.estado = nuevoEstado;
        this.historialCambios += "\nCambio de estado: " + estadoAnterior + " -> " + nuevoEstado;
    }

    public String getIdCita() {
        return idCita;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public TrabajadorMedico getTrabajadorAsignado() {
        return trabajadorAsignado;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public String getTipoCita() {
        return tipoCita;
    }

    public String getEstado() {
        return estado;
    }

    public String getHistorialCambios() {
        return historialCambios;
    }

    public void setTrabajadorAsignado(TrabajadorMedico trabajadorAsignado) {
        this.trabajadorAsignado = trabajadorAsignado;
        this.historialCambios += "\nCambio de trabajador asignado a: " + trabajadorAsignado.getNombreCompleto();
    }

    @Override
    public String toString() {
        return String.format("═══════════════════════════════════════\n" +
                           "ID Cita: %s | Estado: %s\n" +
                           "Paciente: %s\n" +
                           "Fecha: %s | Hora: %s\n" +
                           "Tipo: %s\n" +
                           "Médico: %s (ID: %s)\n" +
                           "═══════════════════════════════════════",
                           idCita, estado, nombrePaciente, fecha, hora, tipoCita,
                           trabajadorAsignado.getNombreCompleto(), trabajadorAsignado.getIdEmpleado());
    }

    public String toStringResumido() {
        return String.format("[%s] %s - %s %s | %s | Dr. %s | Estado: %s",
                           idCita, nombrePaciente, fecha, hora, tipoCita,
                           trabajadorAsignado.getNombreCompleto(), estado);
    }
}
