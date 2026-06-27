import java.util.ArrayList;

// Clase que guarda varios libros en una lista
public class Biblioteca {
    private ArrayList<Libro> libros;

    // Constructor de la biblioteca
    public Biblioteca() {
        libros = new ArrayList<>();
    }

    // Agrega un libro a la lista
    public void agregarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro agregado: " + libro.getTitulo());
    }

    // Busca un libro por titulo
    public Libro buscarLibro(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return libro;
            }
        }
        return null;
    }

    // Muestra todos los libros guardados
    public void mostrarLibros() {
        System.out.println("\n=== LISTA DE LIBROS ===");
        for (Libro libro : libros) {
            libro.mostrarDatos();
        }
    }
}
