# Sistema de biblioteca en Java

Aplicación de consola para gestionar una biblioteca, hecha con programación orientada a objetos.

## Qué hace

- Agrega libros con título, autor e ISBN (no permite repetir el ISBN).
- Busca libros por título o autor, sin distinguir mayúsculas.
- Presta y devuelve libros por ISBN, controlando su estado.
- Lista todos los libros con su disponibilidad.
- Valida la entrada del menú para que el programa no se cierre por errores de escritura.

## Estructura

- `Libro`: representa un libro y su estado (disponible o prestado).
- `Biblioteca`: guarda la colección de libros y las operaciones sobre ella.
- `Main`: menú interactivo por consola.

## Cómo ejecutarlo

Con Java 17 o superior:

    javac -d out src/biblioteca/*.java
    java -cp out biblioteca.Main

También se puede abrir como proyecto de NetBeans.

Los libros se guardan solo mientras el programa está abierto.

## Tecnologías

Java.
