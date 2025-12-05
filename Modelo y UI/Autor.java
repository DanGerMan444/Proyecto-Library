import java.util.Date;

public class Autor {
    private String nombre;
    private String nacionalidad;
    private Date fechaNacimiento;
    private boolean vive;

    // Constructor explícito
    public Autor(String nombre, String nacionalidad, Date fechaNacimiento, boolean vive) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.fechaNacimiento = fechaNacimiento;
        this.vive = vive;
    }

    // Getters y setters muy explícitos
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return this.nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public Date getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public boolean isVive() {
        return this.vive;
    }

    public void setVive(boolean vive) {
        this.vive = vive;
    }

    // Método para mostrar información simple
    public String mostrarResumen() {
        String viveStr = this.vive ? "Sí" : "No";
        String fechaStr = (this.fechaNacimiento == null) ? "Desconocida" : this.fechaNacimiento.toString();
        return this.nombre + " - " + this.nacionalidad + " - Nac.: " + fechaStr + " - Vive: " + viveStr;
    }

    @Override
    public String toString() {
        return this.getNombre();
    }
}
