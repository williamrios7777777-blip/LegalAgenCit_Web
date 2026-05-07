package com.legalagencit.persistencia;

import com.legalagencit.modelo.Cita;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {
    private ConexionBD conexionBD = new ConexionBD();

    // 1. INSERCIÓN
    public void insertarCita(Cita cita) {
        String sql = "INSERT INTO citas (id_cliente, id_abogado, fecha, hora, estado, motivo_detallado) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = conexionBD.conectar(); 
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, cita.getIdCliente());
            pst.setInt(2, cita.getIdAbogado());
            pst.setDate(3, cita.getFechaCita());
            pst.setTime(4, cita.getHoraCita());
            pst.setString(5, cita.getEstadoCita());
            pst.setString(6, cita.getMotivoCita());
            pst.executeUpdate();
            System.out.println("Cita registrada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    // 2. CONSULTA (Listar todas)
    public List<Cita> consultarCitas() {
        List<Cita> lista = new ArrayList<>();
        String sql = "SELECT * FROM citas";
        try (Connection con = conexionBD.conectar(); 
             Statement st = con.createStatement(); 
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Cita c = new Cita();
                c.setIdCita(rs.getInt("id_cita"));
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setEstadoCita(rs.getString("estado"));
                c.setFechaCita(rs.getDate("fecha"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
        return lista;
    }

    // 3. ACTUALIZACIÓN
    public void actualizarEstadoCita(int id, String nuevoEstado) {
        String sql = "UPDATE citas SET estado = ? WHERE id_cita = ?";
        try (Connection con = conexionBD.conectar(); 
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, nuevoEstado);
            pst.setInt(2, id);
            pst.executeUpdate();
            System.out.println("Cita actualizada.");
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    // 4. ELIMINACIÓN
    public void eliminarCita(int id) {
        String sql = "DELETE FROM citas WHERE id_cita = ?";
        try (Connection con = conexionBD.conectar(); 
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Cita eliminada.");
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}