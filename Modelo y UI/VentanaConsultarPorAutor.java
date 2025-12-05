import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;


public class VentanaConsultarPorAutor extends JFrame {
    private Biblioteca biblioteca;

    private JTextField tfNombre;
    private JButton btnBuscar;
    private JButton btnCerrar;

    public VentanaConsultarPorAutor(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;

        setTitle("Consultar libros por autor");
        setSize(480, 180);
        setLayout(new FlowLayout(FlowLayout.LEFT, 12, 12));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        tfNombre = new JTextField(28);
        btnBuscar = new JButton("Buscar");
        btnCerrar = new JButton("Cerrar");

        add(new JLabel("Nombre del autor (parcial o completo):"));
        add(tfNombre);
        add(btnBuscar);
        add(btnCerrar);

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = tfNombre.getText().trim();
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(VentanaConsultarPorAutor.this, "Ingrese un nombre.");
                    return;
                }
                ArrayList<Libro> encontrados = biblioteca.consultarLibrosPorAutor(nombre);
                if (encontrados == null || encontrados.size() == 0) {
                    JOptionPane.showMessageDialog(VentanaConsultarPorAutor.this, "No se encontraron libros para: " + nombre);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                for (Libro l : encontrados) {
                    sb.append(l.getTitulo()).append(" (").append(l.getGenero()).append(")\n");
                }
                JTextArea ta = new JTextArea(sb.toString());
                ta.setEditable(false);
                JScrollPane sp = new JScrollPane(ta);
                sp.setPreferredSize(new Dimension(420, 220));
                JOptionPane.showMessageDialog(VentanaConsultarPorAutor.this, sp, "Resultados", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        setLocationRelativeTo(null);
    }
}
