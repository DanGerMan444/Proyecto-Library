import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Date;

public class VentanaAgregarLibro extends JFrame {
    private Biblioteca biblioteca;

    private JTextField tfTitulo;
    private JTextField tfGenero;
    private JTextField tfFecha;
    private JTextField tfId;
    private JTextField tfPaginas;
    private JList<String> listAutores;
    private JButton btnGuardar;
    private JButton btnCancelar;

    public VentanaAgregarLibro(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;

        setTitle("Agregar Libro");
        setSize(520, 380);
        setLayout(new FlowLayout(FlowLayout.LEFT, 12, 12));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        tfTitulo = new JTextField(30);
        tfGenero = new JTextField(20);
        tfFecha = new JTextField(20);
        tfId = new JTextField(8);
        tfPaginas = new JTextField(8);

        // Lista de autores disponibles (mostramos nombres)
        ArrayList<Autor> autoresDisponibles = biblioteca.getAutores();
        String[] nombres;
        if (autoresDisponibles == null || autoresDisponibles.size() == 0) {
            nombres = new String[] { "(Sin autores)" };
        } else {
            nombres = new String[autoresDisponibles.size()];
            for (int i = 0; i < autoresDisponibles.size(); i++) {
                nombres[i] = autoresDisponibles.get(i).getNombre();
            }
        }

        listAutores = new JList<String>(nombres);
        listAutores.setVisibleRowCount(6);
        listAutores.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane spAutores = new JScrollPane(listAutores);
        spAutores.setPreferredSize(new Dimension(300, 120));

        btnGuardar = new JButton("Guardar libro");
        btnCancelar = new JButton("Cancelar");

        add(new JLabel("Título:"));
        add(tfTitulo);
        add(new JLabel("Género:"));
        add(tfGenero);
        add(new JLabel("Fecha publicación (texto):"));
        add(tfFecha);
        add(new JLabel("ID (número):"));
        add(tfId);
        add(new JLabel("Páginas (número):"));
        add(tfPaginas);
        add(new JLabel("Selecciona autores (Ctrl para varios):"));
        add(spAutores);
        add(btnGuardar);
        add(btnCancelar);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String titulo = tfTitulo.getText().trim();
                String genero = tfGenero.getText().trim();
                String fechaTxt = tfFecha.getText().trim();
                String idTxt = tfId.getText().trim();
                String paginasTxt = tfPaginas.getText().trim();

                if (titulo.isEmpty()) {
                    JOptionPane.showMessageDialog(VentanaAgregarLibro.this, "El título es obligatorio.");
                    return;
                }

                Date fecha = null;
                try {
                    if (!fechaTxt.isEmpty()) fecha = new Date(fechaTxt);
                } catch (Exception ex) {
                    fecha = null;
                }

                int id = 0;
                int paginas = 0;
                try { id = Integer.parseInt(idTxt); } catch (Exception ex) { id = 0; }
                try { paginas = Integer.parseInt(paginasTxt); } catch (Exception ex) { paginas = 0; }

                // construir lista de autores seleccionados
                ArrayList<Autor> autoresSeleccionados = new ArrayList<Autor>();
                int[] indices = listAutores.getSelectedIndices();
                for (int idx : indices) {
                    if (autoresDisponibles != null && autoresDisponibles.size() > idx) {
                        autoresSeleccionados.add(autoresDisponibles.get(idx));
                    }
                }

                // si no hay autores seleccionados, crear uno "Desconocido"
                if (autoresSeleccionados.size() == 0) {
                    Autor desconocido = new Autor("Desconocido", "Desconocido", null, false);
                    autoresSeleccionados.add(desconocido);
                    biblioteca.agregarAutor(desconocido);
                }

                Libro libro = new Libro(titulo, genero, autoresSeleccionados, fecha, id, paginas);
                biblioteca.agregarLibro(libro);

                JOptionPane.showMessageDialog(VentanaAgregarLibro.this, "Libro agregado: " + libro.getTitulo());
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
