package com.mycompany.clasesincronica2;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * Ventana principal con menú de empleados y panel de formulario.
 */
public class VentanaPrincipal extends JFrame {

    private final PanelFormularioEmpleado panelFormulario;

    public VentanaPrincipal() {
        setTitle("ClaseSincronica2 — Empleados");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 340);
        setLocationRelativeTo(null);

        panelFormulario = new PanelFormularioEmpleado(new EmpleadoDAO());

        JMenuBar barraMenu = new JMenuBar();
        JMenu menuEmpleados = new JMenu("Empleados");
        JMenuItem itemCrear = new JMenuItem("Crear empleado");
        itemCrear.addActionListener(e -> {
            panelFormulario.limpiarFormulario();
            panelFormulario.enfocarNombre();
        });
        menuEmpleados.add(itemCrear);
        barraMenu.add(menuEmpleados);
        setJMenuBar(barraMenu);

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBorder(new EmptyBorder(8, 8, 8, 8));
        contenedor.add(panelFormulario, BorderLayout.CENTER);
        add(contenedor);
    }
}
