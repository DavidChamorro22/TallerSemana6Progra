package ec.edu.poo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal {
    //Contenedores principales de la pantalla //
    private JPanel pnlPrincipal;
    private JTabbedPane tbpModulos;

    // Componentes de la Pestaña 1//
    private JComboBox cmbTipo;
    private JLabel lblTipo;
    private JLabel lblCodigo;
    private JTextField txtCodigo;
    private JLabel lblNombre;
    private JTextField txtNombre;
    private JLabel lblRiesgo;
    private JTextField txtRiesgo;
    private JCheckBox chkParche;
    private JLabel lblEspecifico;
    private JTextField txtEspecifico;
    private JButton btnRegistrar;

    // Componentes de la Pestaña 2//
    private JLabel lblBuscarCodigo;
    private JTextField txtBuscarCodigo;
    private JButton btnBuscar;
    private JButton btnAplicarParche;
    private JScrollPane scpResultado;
    private JTextArea txtResultado;

    //Componentes de la Pestaña 3//
    private JButton btnActualizarReporte;
    private JLabel lblTotalActivos;
    private JLabel lblPromedioRiesgo;
    private JLabel lblActivosCriticos;


    private GestorActivos gestor;
    private JFrame ventanaFrame;

    public VentanaPrincipal() {
        // Metodo constructor para inicializar el gestor de datos//
        this.gestor = new GestorActivos();



        // Accion para actualizar las etiquetas de la interfaz //
        cmbTipo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (cmbTipo.getSelectedItem().toString().equals("Servidor")) {
                    lblEspecifico.setText("Sistema Operativo:");
                } else {
                    lblEspecifico.setText("Cantidad de Reglas Activas:");
                }
            }
        });

        // Accion para validar y procesar el registro de un activo //
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String codigo = txtCodigo.getText().trim();
                    String nombre = txtNombre.getText().trim();
                    boolean tieneParche = chkParche.isSelected();

                    int riesgo = 0;
                    String valorEspecifico = "";

                    if (cmbTipo.getSelectedItem().toString().equals("Servidor")) {
                        riesgo = Integer.parseInt(txtRiesgo.getText().trim());
                        valorEspecifico = txtEspecifico.getText().trim();
                    } else {
                        riesgo = Integer.parseInt(txtEspecifico.getText().trim());
                        valorEspecifico = txtRiesgo.getText().trim();
                    }

                    ActivoDigital nuevoActivo;

                    if (cmbTipo.getSelectedItem().toString().equals("Servidor")) {
                        nuevoActivo = new Servidor(codigo, nombre, riesgo, tieneParche, valorEspecifico);
                    } else {
                        int reglas = Integer.parseInt(valorEspecifico);
                        nuevoActivo = new Firewall(codigo, nombre, riesgo, tieneParche, reglas);
                    }

                    if (gestor.registrarActivo(nuevoActivo)) {
                        JOptionPane.showMessageDialog(null, "Activo guardado correctamente.");
                        limpiarFormulario();
                    } else {
                        JOptionPane.showMessageDialog(null, "Error: Código duplicado o datos incorrectos.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Valores numéricos inválidos. Revise el Nivel de Riesgo o Reglas.");
                }
            }
        });

        // Accion para realizar la busqueda por codigo identificador //
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codigo = txtBuscarCodigo.getText().trim();
                ActivoDigital activo = gestor.buscarPorCodigo(codigo);

                if (activo != null) {
                    String reporte = "Código: " + activo.getCodigo() + "\n" +
                            "Nombre: " + activo.getNombre() + "\n" +
                            "Riesgo: " + activo.getNivelRiesgo() + "\n" +
                            "Parcheado: " + (activo.isParcheAplicado() ? "Sí" : "No") + "\n";

                    if (activo instanceof Servidor) {
                        reporte += "S.O.: " + ((Servidor) activo).getSistemaOperativo();
                    } else {
                        reporte += "Reglas Activas: " + ((Firewall) activo).getReglasActivas();
                    }
                    txtResultado.setText(reporte);
                    btnAplicarParche.setEnabled(!activo.isParcheAplicado());
                } else {
                    txtResultado.setText("No se encontro el activo especificado.");
                    btnAplicarParche.setEnabled(false);
                }
            }
        });

        // Accion para modificar el estado de seguridad de un activo //
        btnAplicarParche.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codigo = txtBuscarCodigo.getText().trim();
                if (gestor.aplicarParcheActivo(codigo)) {
                    JOptionPane.showMessageDialog(null, "Parche aplicado.");
                    btnBuscar.doClick();
                }
            }
        });

        //Accion para calcular y presentar los datos estadisticos //
        btnActualizarReporte.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblTotalActivos.setText("Total de Activos Registrados: " + gestor.obtenerCantidadActivos());
                lblPromedioRiesgo.setText(String.format("Promedio Matemático de Riesgo: %.2f", gestor.calcularPromedioRiesgo()));
                lblActivosCriticos.setText("Activos en Estado Crítico (Riesgo >= 8): " + gestor.contarActivosCriticos());
            }
        });
    }

    // Metodo para restaurar los componentes de texto a su estado inicial (vacios)//
    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtRiesgo.setText("");
        txtEspecifico.setText("");
        chkParche.setSelected(false);
    }

    // Metodo para configurar y desplegar el contenedor grafico principal //
    public void mostrarVentana() {
        ventanaFrame = new JFrame("Control de Activos Digitales");
        ventanaFrame.setContentPane(this.pnlPrincipal);
        ventanaFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaFrame.pack();
        ventanaFrame.setLocationRelativeTo(null);
        ventanaFrame.setVisible(true);
    }
}