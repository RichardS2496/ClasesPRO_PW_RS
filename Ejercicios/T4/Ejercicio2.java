import java.util.Scanner;

public class Ejercicio2 {
    public static void main ( String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la calificacion");

        String nota = scanner.nextLine();


        switch (nota.toUpperCase()){
            case "A":
                System.out.println("Excelente");
                break;
            case "B":
                System.out.println("Muy bien");
                break;
            case "C":
                System.out.println("Bien");
                break;
            case "D":
                System.out.println("Suficiente");
                break;
            case "E":
                System.out.println("Insuficiente");
                break;
            case "F":
                System.out.println("Muy mal");
                break;
            default:
                System.out.println("La calificacion no corresponde");
                break;
        }
        scanner.close();
    }
}

