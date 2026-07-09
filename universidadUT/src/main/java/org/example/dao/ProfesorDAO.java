package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Profesor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProfesorDAO {

    public boolean registrarProfesor(Profesor profesor) {
        boolean registrado = false;
        String sql = "INSERT INTO maestros VALUES (?,?,?,?,?)";
        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {
             stm.setInt(1, profesor.getNumExpediente());
             stm.setString(2, profesor.getNombre());
             stm.setString(3, profesor.getCurp());
             stm.setString(4, profesor.getPuesto());
             stm.setDouble(5, profesor.getSueldo());
             stm.executeUpdate();
             System.out.println("Profesor registrado correctamente.");

        } catch (SQLException err) {
            System.out.println("Error al registrar profesor: " + err.getMessage());
        }

        return registrado;
    }
}
