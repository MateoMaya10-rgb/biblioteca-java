package biblioteca;

import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Libro> libros;

    public Biblioteca() {
        libros = new ArrayList<>();
    }

    // Agrega un libro, siempre que no exista ya otro con el mismo ISBN
    public void agregarLibro(String titulo, String autor, String isbn, boolean disponible) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                System.out.println("Ya existe un libro con el ISBN: " + isbn);
                return;
            }
        }
        libros.add(new Libro(titulo, autor, isbn, disponible));
        System.out.println("Libro añadido a la biblioteca: " + titulo);
    }

    // Busca por título o autor, sin distinguir mayúsculas
    public void buscarLibro(String criterio) {
        boolean encontrado = false;
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(criterio) || libro.getAutor().equalsIgnoreCase(criterio)) {
                System.out.println(libro);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron libros con ese criterio.");
        }
    }

    // Presta un libro por ISBN
    public void prestarLibro(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                libro.prestar();
                return;
            }
        }
        System.out.println("Libro no encontrado con el ISBN: " + isbn);
    }

    // Devuelve un libro por ISBN
    public void devolverLibro(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                libro.devolver();
                return;
            }
        }
        System.out.println("Libro no encontrado con el ISBN: " + isbn);
    }

    // Lista todos los libros
    public void listarLibros() {
        if (libros.isEmpty()) {
            System.out.println("No hay libros en la biblioteca.");
        } else {
            for (Libro libro : libros) {
                System.out.println(libro);
            }
        }
    }
}