public class Doctor extends TrabajadorMedico {
    private String especializacion;
    private int capacidadPacientes;
    private double tarifaConsulta;
    private int numeroConsultas;

    public Doctor(String idEmpleado, String nombreCompleto, String departamento,
                 int anosExperiencia, double salarioBase, String especializacion,
                 int capacidadPacientes, double tarifaConsulta) {
        super(idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
        this.especializacion = especializacion;
        this.capacidadPacientes = capacidadPacientes;
        this.tarifaConsulta = tarifaConsulta;
        this.numeroConsultas = 0;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (numeroConsultas * tarifaConsulta);
    }

    public void registrarConsulta() {
        numeroConsultas++;
    }

    public void reiniciarConsultas() {
        numeroConsultas = 0;
    }

    public String getEspecializacion() {
        return especializacion;
    }

    public int getCapacidadPacientes() {
        return capacidadPacientes;
    }

    public double getTarifaConsulta() {
        return tarifaConsulta;
    }

    public int getNumeroConsultas() {
        return numeroConsultas;
    }

    public void setEspecializacion(String especializacion) {
        this.especializacion = especializacion;
    }

    public void setCapacidadPacientes(int capacidadPacientes) {
        this.capacidadPacientes = capacidadPacientes;
    }

    public void setTarifaConsulta(double tarifaConsulta) {
        this.tarifaConsulta = tarifaConsulta;
    }

    @Override
    public String toString() {
        return super.toString() + 
               String.format("\nTipo: Doctor | Especialización: %s | Consultas realizadas: %d | Capacidad: %d pacientes/día | Salario Total: Q%.2f",
                           especializacion, numeroConsultas, capacidadPacientes, calcularSalario());
    }
}
