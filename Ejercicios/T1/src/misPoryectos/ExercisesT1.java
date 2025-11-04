public static void main(String[] args) {
    //Ejercicio 7: Presentación personal

        /*Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese su nombre");
        String name = scanner.nextLine();
        System.out.println("Ingrese su apellido");
        String surname = scanner.nextLine();
        System.out.println("Ingrese su edad");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingrese su ubicacion");
        String location = scanner.nextLine();

        scanner.close();

        System.out.println("¡Hola! Me llamo "+name+ " "+surname+".");
        System.out.println("Tengo "+age+" años y vivo en "+location+".");*/

    //Ejercicio 8: Calculadora de área de un rectángulo

        /*Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el valor de la base del retangulo en cm");
        int baseRectangulo = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingrese el valor de la altura del recangulo en cm");
        int alturaRectangulo = scanner.nextInt();
        scanner.nextLine();

        int calculoAreaRectangulo = alturaRectangulo*baseRectangulo;

        System.out.println("El area del rectangulo es de: "+calculoAreaRectangulo);*/


    // Ejercicio 9: Información de un producto

    Scanner scanner = new Scanner(System.in);

    System.out.println("Ingrese el nombre del producto");
    String productoNombre = scanner.nextLine();
    System.out.println("Introduzca el precio del producto");
    double productoPrecio = scanner.nextInt();
    scanner.nextLine();
    System.out.println("Ingrese el codigo del producto");
    String productoCodigo = scanner.nextLine();
    System.out.println("El producto se encuentra disponible?");
    boolean productoEsDisponible = scanner.nextBoolean();
    scanner.nextLine();

    System.out.println("Información recibida...");
    System.out.println("INFORMACIÓN DEL PRODUCTO");
    System.out.println("------------------------------------");
    System.out.println("Nombre: " + productoNombre);
    System.out.println("Precio: " + productoPrecio + "€");
    System.out.println("Código: " + productoCodigo);
    System.out.println("Disponible: " + productoEsDisponible);


}
