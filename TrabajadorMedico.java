
public abstract class TrabajadorMedico {
    protected String idEmpleado;
    protected String nombreCompleto;
    protected String departamento;
    protected int anosExperiencia;
    protected double salarioBase;

    public TrabajadorMedico(String idEmpleado, String nombreCompleto, String departamento, 
                           int anosExperiencia, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombreCompleto = nombreCompleto;
        this.departamento = departamento;
        this.anosExperiencia = anosExperiencia;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getDepartamento() {
        return departamento;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Nombre: %s | Departamento: %s | Experiencia: %d años | Salario Base: Q%.2f",
                           idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
    }
}
