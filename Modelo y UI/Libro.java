import java.util.ArrayList;
import java.util.Date;

public class Libro {
    private String titulo;
    private String genero;
    private ArrayList<Autor> autores; // lista explícita de autores
    private Date fechaPublicacion;
    private int idLibro;
    private int cantidadPaginas;

    // Constructor explícito
    public Libro(String titulo, String genero, ArrayList<Autor> autores, Date fechaPublicacion, int idLibro, int cantidadPaginas) {
        this.titulo = titulo;
        this.genero = genero;
        this.autores = autores;
        this.fechaPublicacion = fechaPublicacion;
        this.idLibro = idLibro;
        this.cantidadPaginas = cantidadPaginas;
    }

    // Getters y setters muy explícitos
    public String getTitulo() {
        return this.titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return this.genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public ArrayList<Autor> getAutores() {
        return this.autores;
    }

    public void setAutores(ArrayList<Autor> autores) {
        this.autores = autores;
    }

    public Date getFechaPublicacion() {
        return this.fechaPublicacion;
    }

    public void setFechaPublicacion(Date fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public int getIdLibro() {
        return this.idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public int getCantidadPaginas() {
        return this.cantidadPaginas;
    }

    public void setCantidadPaginas(int cantidadPaginas) {
        this.cantidadPaginas = cantidadPaginas;
    }

    // Mostrar info en consola (estilo noob)
    public void mostrarInfo() {
        System.out.println("------ Información del libro ------");
        System.out.println("Título: " + this.titulo);
        System.out.println("Género: " + this.genero);
        System.out.print("Autor(es): ");
        if (this.autores != null && this.autores.size() > 0) {
            for (int i = 0; i < this.autores.size(); i++) {
                Autor a = this.autores.get(i);
                System.out.print(a.getNombre());
                if (i < this.autores.size() - 1) System.out.print(", ");
            }
            System.out.println();
        } else {
            System.out.println("Sin autores");
        }
        System.out.println("Fecha de publicación: " + ((this.fechaPublicacion == null) ? "Desconocida" : this.fechaPublicacion.toString()));
        System.out.println("ID: " + this.idLibro);
        System.out.println("Páginas: " + this.cantidadPaginas);
        System.out.println("----------------------------------");
    }

    @Override
    public String toString() {
        return this.titulo;
    }
}
