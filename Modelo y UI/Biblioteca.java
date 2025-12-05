import java.util.ArrayList;

public class Biblioteca {
    private String nombre;
    private ArrayList<Libro> libros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Autor> autores;
    private String direccion;
    private int telefono;

    // Constructor explícito
    public Biblioteca(String nombre, String direccion, int telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.libros = new ArrayList<Libro>();
        this.usuarios = new ArrayList<Usuario>();
        this.autores = new ArrayList<Autor>();
    }

    // Getters y setters
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Libro> getLibros() {
        return this.libros;
    }

    public void setLibros(ArrayList<Libro> libros) {
        this.libros = libros;
    }

    public ArrayList<Usuario> getUsuarios() {
        return this.usuarios;
    }

    public void setUsuarios(ArrayList<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public ArrayList<Autor> getAutores() {
        return this.autores;
    }

    public void setAutores(ArrayList<Autor> autores) {
        this.autores = autores;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getTelefono() {
        return this.telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    // Métodos pedidos por la consigna (versión simple y clara)
    public void agregarAutor(Autor autor) {
        // no comprobar duplicados para mantenerlo simple (estilo principiante)
        this.autores.add(autor);
    }

    public void agregarLibro(Libro libro) {
        this.libros.add(libro);
        // añadir autores del libro a la lista de autores si no están (básico)
        if (libro.getAutores() != null) {
            for (Autor a : libro.getAutores()) {
                if (!this.autores.contains(a)) {
                    this.autores.add(a);
                }
            }
        }
    }

    // Consultar libros por autor (nombre)
    public ArrayList<Libro> consultarLibrosPorAutor(String nombreAutor) {
        ArrayList<Libro> resultado = new ArrayList<Libro>();
        for (Libro l : this.libros) {
            ArrayList<Autor> la = l.getAutores();
            if (la != null) {
                for (Autor a : la) {
                    if (a.getNombre().equalsIgnoreCase(nombreAutor)) {
                        resultado.add(l);
                        break;
                    }
                }
            }
        }
        return resultado;
    }

    // Consultar libros por género
    public ArrayList<Libro> consultarLibrosPorGenero(String genero) {
        ArrayList<Libro> resultado = new ArrayList<Libro>();
        for (Libro l : this.libros) {
            if (l.getGenero() != null && l.getGenero().equalsIgnoreCase(genero)) {
                resultado.add(l);
            }
        }
        return resultado;
    }
}
