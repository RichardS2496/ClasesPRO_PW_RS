import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduce el primer numero");
        double num1 =  scanner.nextInt();
        scanner.nextLine();
        System.out.println("Introduce el segundo numero");
        double num2 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Introduce el simbolo de la operacion que quieras ejecutar");
        String operation = scanner.nextLine();

        switch (operation){
            case "+":
                System.out.println("Haz seleccionado Suma");
                System.out.println(num1 + num2);
                break;
            case "-":
                System.out.println("Haz seleccionado Resta");
                System.out.println(num1 - num2);
                break;
            case "*":
                System.out.println("Haz seleccionado Multiplicacion");
                System.out.println(num1 * num2);
                break;
            case "/":
                System.out.println("Haz seleccionado Division");
                System.out.println(num1 / num2);
                break;
            default:
                System.out.println("Operacion no valida...\n vuelva a intentar");
                //System.out.println("Vuelva a intentar");
                break;
        }
        scanner.close();
    }
}
