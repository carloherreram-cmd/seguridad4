package com.mycompany.clasesincronica2;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Formulario de alta de empleado: nombre, dirección, comuna y teléfono.
 */
public class PanelFormularioEmpleado extends JPanel {

    private final EmpleadoDAO empleadoDAO;

    private final JTextField campoNombre = new JTextField(24);
    private final JTextField campoDireccion = new JTextField(24);
    private final JTextField campoComuna = new JTextField(24);
    private final JTextField campoTelefono = new JTextField(24);

    public PanelFormularioEmpleado(EmpleadoDAO empleadoDAO) {
        this.empleadoDAO = empleadoDAO;
        setBorder(new EmptyBorder(16, 20, 16, 20));
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0;
        add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        add(campoNombre, gbc);

        fila++;
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0;
        add(new JLabel("Dirección:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        add(campoDireccion, gbc);

        fila++;
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0;
        add(new JLabel("Comuna:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        add(campoComuna, gbc);

        fila++;
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0;
        add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        add(campoTelefono, gbc);

        fila++;
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        JButton btnCrear = new JButton("Registrar empleado");
        btnCrear.addActionListener(e -> registrarEmpleado());
        add(btnCrear, gbc);
    }

    public void limpiarFormulario() {
        campoNombre.setText("");
        campoDireccion.setText("");
        campoComuna.setText("");
        campoTelefono.setText("");
    }

    public void enfocarNombre() {
        campoNombre.requestFocusInWindow();
    }

    private void registrarEmpleado() {
        String nombre = campoNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese al menos el nombre del empleado.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE);
            enfocarNombre();
            return;
        }
        String direccion = campoDireccion.getText().trim();
        String comuna = campoComuna.getText().trim();
        String telefono = campoTelefono.getText().trim();
        try {
            empleadoDAO.insertar(nombre, direccion, comuna, telefono);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo guardar en la base de datos.\n" + e.getMessage(),
                    "Error de base de datos",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(
                this,
                "Registro insertado con exito",
                "Confirmación",
                JOptionPane.INFORMATION_MESSAGE);
        limpiarFormulario();
        enfocarNombre();
    }
}
