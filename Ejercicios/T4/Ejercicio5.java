import java.util.Scanner;

public class Ejercicio5 {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduce un mes en numero");
        int month = scanner.nextInt();
        scanner.nextLine();



        switch (month){
            case 1,2,12:
                System.out.println("Invierno");
                break;
            case 3,4,5:
                System.out.println("Primavera");
                break;
            case 6,7,8:
                System.out.println("Verano");
                break;
            case 9,10,11:
                System.out.println("Otono");
                break;
            default:
                System.out.println("Mes no valido");
                break;
        }
        scanner.close();
    }
}
