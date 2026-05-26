package ec.edu.poo;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Instanciamos la clase con sus variables
                VentanaPrincipal app = new VentanaPrincipal();
                // Mostramos el Frame contenedor externo
                app.mostrarVentana();
            }
        });
    }
}
































