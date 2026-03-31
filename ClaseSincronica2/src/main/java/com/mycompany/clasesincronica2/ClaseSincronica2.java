package com.mycompany.clasesincronica2;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author admin
 */
public class ClaseSincronica2 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (ClassNotFoundException
                    | InstantiationException
                    | IllegalAccessException
                    | javax.swing.UnsupportedLookAndFeelException e) {
                // Se usa el L&F por defecto si el del sistema falla
            }
            new VentanaPrincipal().setVisible(true);
        });
    }
}
