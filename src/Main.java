// Programa principal para probar las clases
public class Main {
    public static void main(String[] args) {
        // Se crea el objeto biblioteca
        Biblioteca biblioteca = new Biblioteca();

        // Se crean algunos libros usando el constructor
        Libro libro1 = new Libro("El Principito", "Antoine de Saint-Exupery", 1943);
        Libro libro2 = new Libro("Don Quijote", "Miguel de Cervantes", 1605);
        Libro libro3 = new Libro("Cien anios de soledad", "Gabriel Garcia Marquez", 1967);

        // Se agregan los libros a la biblioteca
        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);

        // Se muestran los libros al inicio
        biblioteca.mostrarLibros();

        // Prueba de prestar y devolver libros
        libro1.prestar();
        libro1.prestar();
        libro1.devolver();

        // Busqueda de un libro por titulo
        Libro encontrado = biblioteca.buscarLibro("Don Quijote");

        if (encontrado != null) {
            System.out.println("\nLibro encontrado:");
            encontrado.mostrarDatos();
        } else {
            System.out.println("No se encontro el libro.");
        }

        // Se muestra la lista final
        biblioteca.mostrarLibros();
    }
}
