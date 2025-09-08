public abstract class Empleado {
    protected int numEmpleado;
    protected String nombreEmpleado;
    protected double sueldo;

    public Empleado(int numEmpleado, String nombreEmpleado, double sueldo) {
        this.numEmpleado = numEmpleado;
        this.nombreEmpleado = nombreEmpleado;
        this.sueldo = sueldo;
    }

    public abstract double calcularSueldo();
}
