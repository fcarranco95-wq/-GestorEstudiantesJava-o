// Clase sencilla para guardar los datos de un libro
public class Libro {
    private String titulo;
    private String autor;
    private int anio;
    private boolean disponible;

    // Constructor: se usa cuando se crea un libro nuevo
    public Libro(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.disponible = true;
    }

    // Este metodo sirve para prestar un libro si esta disponible
    public void prestar() {
        if (disponible) {
            disponible = false;
            System.out.println("Se presto el libro: " + titulo);
        } else {
            System.out.println("El libro no esta disponible: " + titulo);
        }
    }

    // Este metodo vuelve a marcar el libro como disponible
    public void devolver() {
        disponible = true;
        System.out.println("Se devolvio el libro: " + titulo);
    }

    // Muestra los datos del libro en la consola
    public void mostrarDatos() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Anio: " + anio);
        System.out.println("Disponible: " + (disponible ? "Si" : "No"));
        System.out.println("-----------------------------");
    }

    // Se usa para buscar el libro por titulo desde la clase Biblioteca
    public String getTitulo() {
        return titulo;
    }
}
