import java.util.ArrayList;

public class Usuario {
    private int idUsuario;
    private String nombre;
    private ArrayList<Libro> librosPrestados;

    // Constructor explícito
    public Usuario(int idUsuario, String nombre) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.librosPrestados = new ArrayList<Libro>();
    }

    // Getters y setters
    public int getIdUsuario() {
        return this.idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Libro> getLibrosPrestados() {
        return this.librosPrestados;
    }

    public void setLibrosPrestados(ArrayList<Libro> librosPrestados) {
        this.librosPrestados = librosPrestados;
    }

    // Métodos sencillos para simular préstamo (no usados en la entrega si no quieres)
    public void prestarLibro(Libro libro) {
        this.librosPrestados.add(libro);
    }

    public void devolverLibro(Libro libro) {
        this.librosPrestados.remove(libro);
    }
}
