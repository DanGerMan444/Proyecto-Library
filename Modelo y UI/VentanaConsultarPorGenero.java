import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class VentanaConsultarPorGenero extends JFrame {
    private Biblioteca biblioteca;

    private JTextField tfGenero;
    private JButton btnBuscar;
    private JButton btnCerrar;

    public VentanaConsultarPorGenero(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;

        setTitle("Consultar libros por género");
        setSize(480, 180);
        setLayout(new FlowLayout(FlowLayout.LEFT, 12, 12));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        tfGenero = new JTextField(28);
        btnBuscar = new JButton("Buscar");
        btnCerrar = new JButton("Cerrar");

        add(new JLabel("Género:"));
        add(tfGenero);
        add(btnBuscar);
        add(btnCerrar);

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String genero = tfGenero.getText().trim();
                if (genero.isEmpty()) {
                    JOptionPane.showMessageDialog(VentanaConsultarPorGenero.this, "Ingrese un género.");
                    return;
                }
                ArrayList<Libro> encontrados = biblioteca.consultarLibrosPorGenero(genero);
                if (encontrados == null || encontrados.size() == 0) {
                    JOptionPane.showMessageDialog(VentanaConsultarPorGenero.this, "No se encontraron libros del género: " + genero);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                for (Libro l : encontrados) {
                    sb.append("Título: ").append(l.getTitulo()).append(" | Autor(es): ");
                    ArrayList<Autor> la = l.getAutores();
                    if (la != null) {
                        for (int i = 0; i < la.size(); i++) {
                            sb.append(la.get(i).getNombre());
                            if (i < la.size() - 1) sb.append(", ");
                        }
                    }
                    sb.append("\n");
                }
                JTextArea ta = new JTextArea(sb.toString());
                ta.setEditable(false);
                JScrollPane sp = new JScrollPane(ta);
                sp.setPreferredSize(new Dimension(420, 220));
                JOptionPane.showMessageDialog(VentanaConsultarPorGenero.this, sp, "Resultados", JOptionPane.INFORMATION_MESSAGE);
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
