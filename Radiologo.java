public class Radiologo extends TrabajadorMedico {
    private String[] equiposCertificados;
    private double tarifaPorEstudio;
    private int numeroEstudios;

    public Radiologo(String idEmpleado, String nombreCompleto, String departamento,
                    int anosExperiencia, double salarioBase, String[] equiposCertificados,
                    double tarifaPorEstudio) {
        super(idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
        this.equiposCertificados = equiposCertificados;
        this.tarifaPorEstudio = tarifaPorEstudio;
        this.numeroEstudios = 0;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (numeroEstudios * tarifaPorEstudio);
    }

    public void realizarEstudio() {
        numeroEstudios++;
    }

    public void reiniciarEstudios() {
        numeroEstudios = 0;
    }

    public String[] getEquiposCertificados() {
        return equiposCertificados;
    }

    public double getTarifaPorEstudio() {
        return tarifaPorEstudio;
    }

    public int getNumeroEstudios() {
        return numeroEstudios;
    }

    public void setEquiposCertificados(String[] equiposCertificados) {
        this.equiposCertificados = equiposCertificados;
    }

    public void setTarifaPorEstudio(double tarifaPorEstudio) {
        this.tarifaPorEstudio = tarifaPorEstudio;
    }

    @Override
    public String toString() {
        String equipos = String.join(", ", equiposCertificados);
        return super.toString() + 
               String.format("\nTipo: Radiólogo | Equipos certificados: %s | Estudios realizados: %d | Salario Total: Q%.2f",
                           equipos, numeroEstudios, calcularSalario());
    }
}
