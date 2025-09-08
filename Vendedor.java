public class Vendedor extends Empleado {
    private double comision;

    public Vendedor(int numEmpleado, String nombreEmpleado, double sueldo, double comision) {
        super(numEmpleado, nombreEmpleado, sueldo);
        this.comision = comision;
    }

    @Override
    public double calcularSueldo() {
        return sueldo + comision;
    }
}
