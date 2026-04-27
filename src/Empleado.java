public abstract class Empleado {

    private String nombre;
    private int horasTrabajadas;
    private double pagoHora;

    public Empleado(String nombre, int horasTrabajadas, double pagoHora) {
        this.nombre = nombre;
        this.horasTrabajadas = horasTrabajadas;
        this.pagoHora = pagoHora;
    }
    public Empleado(String nombre, double pagoHora) {
        this.nombre = nombre;
        this.horasTrabajadas = 40;
        this.pagoHora = pagoHora;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void calcularSalario() {
        double total = pagoHora*horasTrabajadas;
        System.out.println("total salario: " + total);
    }

    public void mostrardatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Horas trabajadas: " + horasTrabajadas);
        System.out.println("Pago por hora: " + pagoHora);
    }

}
