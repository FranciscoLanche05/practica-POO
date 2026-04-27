
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Ingrese las horas trabajadas: ");
        int horas = sc.nextInt();
        System.out.println("Ingrese el costo por hora: ");
        double valor = sc.nextDouble();

        EmpleadoPorhoras empleado1 = new EmpleadoPorhoras(nombre,horas,valor);
        EmpleadoPorhoras empleado2 = new EmpleadoPorhoras(nombre,40,valor);

        empleado1.calcularSalario();
        empleado1.mostrardatos();

    }
}