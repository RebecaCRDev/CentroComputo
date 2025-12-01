package com.centrocomputo.dao;

import com.centrocomputo.model.Ticket;
import com.centrocomputo.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    public boolean crearTicket(String titulo, String descripcion, String creadoPor) {

        String sql = "INSERT INTO tickets(titulo, descripcion, usuario_creador) VALUES (?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.setString(2, descripcion);
            stmt.setString(3, creadoPor);

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Ticket> listarTicketsTecnico(String tecnico) {

        List<Ticket> lista = new ArrayList<>();

        String sql = "SELECT * FROM tickets " +
                     "WHERE tecnico_asignado IS NULL OR tecnico_asignado = ? " +
                     "ORDER BY fecha_creacion DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tecnico);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Ticket(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("descripcion"),
                        rs.getString("estado"),
                        rs.getString("usuario_creador"),
                        rs.getString("tecnico_asignado"),
                        rs.getTimestamp("fecha_creacion")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public List<Ticket> listarTicketsUsuario(String usuario) {

        List<Ticket> lista = new ArrayList<>();

        String sql = "SELECT * FROM tickets WHERE usuario_creador=? ORDER BY fecha_creacion DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Ticket(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("descripcion"),
                        rs.getString("estado"),
                        rs.getString("usuario_creador"),
                        rs.getString("tecnico_asignado"),
                        rs.getTimestamp("fecha_creacion")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public List<Ticket> listarTickets() {

        List<Ticket> lista = new ArrayList<>();

        String sql = "SELECT * FROM tickets ORDER BY fecha_creacion DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Ticket(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("descripcion"),
                        rs.getString("estado"),
                        rs.getString("usuario_creador"),
                        rs.getString("tecnico_asignado"),
                        rs.getTimestamp("fecha_creacion")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public boolean asignarTicket(int id, String tecnico) {

        String sql = "UPDATE tickets SET tecnico_asignado=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tecnico);
            stmt.setInt(2, id);

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizarEstado(int id, String estado) {

        String sql = "UPDATE tickets SET estado=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estado);
            stmt.setInt(2, id);

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}