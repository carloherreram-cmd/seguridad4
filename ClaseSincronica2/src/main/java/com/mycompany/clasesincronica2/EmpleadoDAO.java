package com.mycompany.clasesincronica2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Persistencia de empleados en la tabla {@code empleado} (base {@code empleados}).
 */
public class EmpleadoDAO {

    private static final String SQL_INSERT = """
            INSERT INTO empleado (nombre, direccion, comuna, telefono)
            VALUES (?, ?, ?, ?)
            """;

    public void insertar(String nombre, String direccion, String comuna, String telefono) throws SQLException {
        try (Connection c = ConexionBD.obtenerConexion();
                PreparedStatement ps = c.prepareStatement(SQL_INSERT)) {
            ps.setString(1, nombre);
            ps.setString(2, direccion);
            ps.setString(3, comuna);
            ps.setString(4, telefono);
            ps.executeUpdate();
        }
    }
}
