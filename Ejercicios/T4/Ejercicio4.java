import java.util.Scanner;

public class Ejercicio4 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- MENÚ ---\n1. Ver perfil\n2. Configuración\n3. Ayuda\n4. Salir");

        System.out.println("Elige una opcion");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice){
            case 1:
                System.out.println("Has seleccionado: Ver perfil");
                break;
            case 2:
                System.out.println("Has seleccionado: Condiguracion");
                break;
            case 3:
                System.out.println("Has seleccionado: Ayuda");
                break;
            case 4:
                System.out.println("Saliendo del sistema");
                break;
            default:
                System.out.println("Opcion no valida");
                break;
        }

        scanner.close();

    }

}
