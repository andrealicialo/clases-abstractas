public class Vigilante extends Empleado {
    private double horasExtras;

    public Vigilante(int numEmpleado, String nombreEmpleado, double sueldo, double horasExtras) {
        super(numEmpleado, nombreEmpleado, sueldo);
        this.horasExtras = horasExtras;
    }

    @Override
    public double calcularSueldo() {
        return sueldo + horasExtras;
    }
}
