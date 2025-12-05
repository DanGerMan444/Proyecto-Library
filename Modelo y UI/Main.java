public class Main {
    public static void main(String[] args) {
        // Simplemente lanzamos la ventana principal (la UI crea la Biblioteca)
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new VentanaPrincipal().setVisible(true);
            }
        });
    }
}
