public class Main {
    public static void main(String[] args) {
        Vendedor vendedor = new Vendedor(1, "Carlos Pérez", 5000, 1200);
        Vigilante vigilante = new Vigilante(2, "Ana López", 4500, 800);

        System.out.println("Sueldo del Vendedor: " + vendedor.calcularSueldo());
        System.out.println("Sueldo del Vigilante: " + vigilante.calcularSueldo());
    }
}
