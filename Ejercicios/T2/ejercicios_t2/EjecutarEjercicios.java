package ejercicios_t2;
import java.util.Scanner;

public class EjecutarEjercicio {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Exercise01 ejercicio01 = new Exercise01();
        ejercicio01.ejecutarOperacionesAritmeticas(scanner);
        scanner.close();
    }
}
