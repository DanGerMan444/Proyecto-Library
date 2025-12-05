import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;

public class VentanaAgregarAutor extends JFrame {
    private Biblioteca biblioteca;

    private JTextField tfNombre;
    private JTextField tfNacionalidad;
    private JTextField tfFecha;
    private JCheckBox cbVive;
    private JButton btnGuardar;
    private JButton btnCancelar;

    public VentanaAgregarAutor(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;

        setTitle("Agregar Autor");
        setSize(360, 240);
        setLayout(new GridLayout(5, 2, 8, 8));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        tfNombre = new JTextField();
        tfNacionalidad = new JTextField();
        tfFecha = new JTextField();
        cbVive = new JCheckBox("Vive");

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        add(new JLabel("Nombre:"));
        add(tfNombre);
        add(new JLabel("Nacionalidad:"));
        add(tfNacionalidad);
        add(new JLabel("Fecha nacimiento (texto):"));
        add(tfFecha);
        add(cbVive);
        add(new JLabel()); // celda vacía
        add(btnGuardar);
        add(btnCancelar);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = tfNombre.getText().trim();
                String nacionalidad = tfNacionalidad.getText().trim();
                String fechaTxt = tfFecha.getText().trim();
                boolean vive = cbVive.isSelected();

                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(VentanaAgregarAutor.this, "El nombre es obligatorio.");
                    return;
                }

                Date fecha = null;
                try {
                    if (!fechaTxt.isEmpty()) {
                        fecha = new Date(fechaTxt); // constructor simple, estilo noob
                    }
                } catch (Exception ex) {
                    fecha = null;
                }

                Autor autor = new Autor(nombre, nacionalidad, fecha, vive);
                biblioteca.agregarAutor(autor);

                JOptionPane.showMessageDialog(VentanaAgregarAutor.this, "Autor agregado: " + autor.getNombre());
                dispose();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        setLocationRelativeTo(null);
    }
}
