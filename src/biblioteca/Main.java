package biblioteca;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- Menú de Biblioteca ---");
            System.out.println("1. Agregar libro");
            System.out.println("2. Buscar libro");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Listar libros");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            // Se lee como texto para que una letra no cierre el programa con un error
            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine();
                    biblioteca.agregarLibro(titulo, autor, isbn, true);
                    break;
                case 2:
                    System.out.print("Escribe el título o autor: ");
                    String criterio = scanner.nextLine();
                    biblioteca.buscarLibro(criterio);
                    break;
                case 3:
                    System.out.print("Escribe el ISBN del libro a prestar: ");
                    isbn = scanner.nextLine();
                    biblioteca.prestarLibro(isbn);
                    break;
                case 4:
                    System.out.print("Escribe el ISBN del libro a devolver: ");
                    isbn = scanner.nextLine();
                    biblioteca.devolverLibro(isbn);
                    break;
                case 5:
                    biblioteca.listarLibros();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}