import java.util.Scanner;

public class Ejercicio1 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un número del 1 al 7");

        int dayInserted = scanner.nextInt();
        scanner.nextLine();

        switch (dayInserted){
            case 1:
                System.out.println("El dia corresponde al Lunes");
                break;
            case 2:
                System.out.println("El dia corresponde al Martes");
                break;
            case 3:
                System.out.println("El dia corresponde al Miercoles");
                break;
            case 4:
                System.out.println("El dia corresponde al Jueves");
                break;
            case 5:
                System.out.println("El dia corresponde al Viernes");
                break;
            case 6:
                System.out.println("El dia corresponde al Sabado");
                break;
            case 7:
                System.out.println("El dia corresponde al Domingo");
                break;

            default:
                System.out.println("El numero no corresponde a ningun dia de la semana");
        }
        scanner.close();
    }
}
