public class Enfermero extends TrabajadorMedico {
    private String tipoTurno;
    private String nivelCertificacion;
    private double bonificacionNocturna;

    public Enfermero(String idEmpleado, String nombreCompleto, String departamento,
                    int anosExperiencia, double salarioBase, String tipoTurno,
                    String nivelCertificacion) {
        super(idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
        this.tipoTurno = tipoTurno;
        this.nivelCertificacion = nivelCertificacion;
        this.bonificacionNocturna = tipoTurno.equalsIgnoreCase("nocturno") ? salarioBase * 0.20 : 0;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bonificacionNocturna;
    }

    public void cambiarTurno(String nuevoTurno) {
        this.tipoTurno = nuevoTurno;
        this.bonificacionNocturna = nuevoTurno.equalsIgnoreCase("nocturno") ? salarioBase * 0.20 : 0;
    }

    public String getTipoTurno() {
        return tipoTurno;
    }

    public String getNivelCertificacion() {
        return nivelCertificacion;
    }

    public double getBonificacionNocturna() {
        return bonificacionNocturna;
    }

    public void setNivelCertificacion(String nivelCertificacion) {
        this.nivelCertificacion = nivelCertificacion;
    }

    @Override
    public String toString() {
        return super.toString() + 
               String.format("\nTipo: Enfermero | Turno: %s | Certificación: %s | Bonificación: Q%.2f | Salario Total: Q%.2f",
                           tipoTurno, nivelCertificacion, bonificacionNocturna, calcularSalario());
    }
}
