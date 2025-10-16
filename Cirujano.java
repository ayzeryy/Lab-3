public class Cirujano extends TrabajadorMedico {
    private String[] tiposOperaciones;
    private int horasCirugiaDisponibles;
    private int horasCirugiaRealizadas;
    private double tarifaPorHora;
    private double bonoPorRiesgo;

    public Cirujano(String idEmpleado, String nombreCompleto, String departamento,
                   int anosExperiencia, double salarioBase, String[] tiposOperaciones,
                   int horasCirugiaDisponibles, double tarifaPorHora, double bonoPorRiesgo) {
        super(idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
        this.tiposOperaciones = tiposOperaciones;
        this.horasCirugiaDisponibles = horasCirugiaDisponibles;
        this.tarifaPorHora = tarifaPorHora;
        this.bonoPorRiesgo = bonoPorRiesgo;
        this.horasCirugiaRealizadas = 0;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (horasCirugiaRealizadas * tarifaPorHora) + bonoPorRiesgo;
    }

    public void realizarCirugia(int horas) {
        if (horas > 0 && (horasCirugiaRealizadas + horas) <= horasCirugiaDisponibles) {
            horasCirugiaRealizadas += horas;
        }
    }

    public void reiniciarHoras() {
        horasCirugiaRealizadas = 0;
    }

    public String[] getTiposOperaciones() {
        return tiposOperaciones;
    }

    public int getHorasCirugiaDisponibles() {
        return horasCirugiaDisponibles;
    }

    public int getHorasCirugiaRealizadas() {
        return horasCirugiaRealizadas;
    }

    public double getTarifaPorHora() {
        return tarifaPorHora;
    }

    public double getBonoPorRiesgo() {
        return bonoPorRiesgo;
    }

    public void setTiposOperaciones(String[] tiposOperaciones) {
        this.tiposOperaciones = tiposOperaciones;
    }

    public void setHorasCirugiaDisponibles(int horasCirugiaDisponibles) {
        this.horasCirugiaDisponibles = horasCirugiaDisponibles;
    }

    public void setTarifaPorHora(double tarifaPorHora) {
        this.tarifaPorHora = tarifaPorHora;
    }

    public void setBonoPorRiesgo(double bonoPorRiesgo) {
        this.bonoPorRiesgo = bonoPorRiesgo;
    }

    @Override
    public String toString() {
        String operaciones = String.join(", ", tiposOperaciones);
        return super.toString() + 
               String.format("\nTipo: Cirujano | Operaciones: %s | Horas realizadas: %d/%d | Bono: Q%.2f | Salario Total: Q%.2f",
                           operaciones, horasCirugiaRealizadas, horasCirugiaDisponibles, bonoPorRiesgo, calcularSalario());
    }
}
