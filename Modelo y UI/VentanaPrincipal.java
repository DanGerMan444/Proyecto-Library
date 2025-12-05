import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame {
    private Biblioteca biblioteca;

    private JButton btnAgregarAutor;
    private JButton btnAgregarLibro;
    private JButton btnConsultarAutor;
    private JButton btnConsultarGenero;
    private JButton btnListarLibros;

    public VentanaPrincipal() {
        // Crear biblioteca vacía (modelo)
        biblioteca = new Biblioteca("Biblioteca Personal", "Calle 123", 123456789);

        setTitle("Biblioteca Personal - Principal");
        setSize(520, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 20));

        btnAgregarAutor = new JButton("Agregar autor");
        btnAgregarLibro = new JButton("Agregar libro");
        btnConsultarAutor = new JButton("Consultar por autor");
        btnConsultarGenero = new JButton("Consultar por género");
        btnListarLibros = new JButton("Listar todos los libros");

        add(btnAgregarAutor);
        add(btnAgregarLibro);
        add(btnConsultarAutor);
        add(btnConsultarGenero);
        add(btnListarLibros);

        // Listeners - abren nuevas ventanas y les pasan la referencia de la biblioteca
        btnAgregarAutor.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                VentanaAgregarAutor v = new VentanaAgregarAutor(biblioteca);
                v.setLocationRelativeTo(VentanaPrincipal.this);
                v.setVisible(true);
            }
        });

        btnAgregarLibro.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                VentanaAgregarLibro v = new VentanaAgregarLibro(biblioteca);
                v.setLocationRelativeTo(VentanaPrincipal.this);
                v.setVisible(true);
            }
        });

        btnConsultarAutor.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                VentanaConsultarPorAutor v = new VentanaConsultarPorAutor(biblioteca);
                v.setLocationRelativeTo(VentanaPrincipal.this);
                v.setVisible(true);
            }
        });

        btnConsultarGenero.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                VentanaConsultarPorGenero v = new VentanaConsultarPorGenero(biblioteca);
                v.setLocationRelativeTo(VentanaPrincipal.this);
                v.setVisible(true);
            }
        });

        btnListarLibros.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Mostrar listado simple en un JOptionPane
                java.util.ArrayList<Libro> todos = biblioteca.getLibros();
                if (todos == null || todos.size() == 0) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "No hay libros en la colección.");
                    return;
                }
                StringBuilder sb = new StringBuilder();
                for (Libro l : todos) {
                    sb.append("Título: ").append(l.getTitulo())
                      .append(" | Género: ").append(l.getGenero())
                      .append(" | ID: ").append(l.getIdLibro()).append("\n");
                }
                JTextArea ta = new JTextArea(sb.toString());
                ta.setEditable(false);
                JScrollPane sp = new JScrollPane(ta);
                sp.setPreferredSize(new Dimension(480, 260));
                JOptionPane.showMessageDialog(VentanaPrincipal.this, sp, "Listado de libros", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Centrar ventana
        setLocationRelativeTo(null);
    }
}
