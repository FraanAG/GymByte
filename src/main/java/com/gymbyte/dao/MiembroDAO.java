package com.gymbyte.dao;

import com.gymbyte.model.Miembro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MiembroDAO {

    private final Connection con;

    public MiembroDAO(Connection con) {
        this.con = con;
    }

    public List<Miembro> listar() throws SQLException {
        List<Miembro> lista = new ArrayList<>();
        String sql = "SELECT id_miembro, nombre, telefono, correo, estado FROM miembro";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Miembro m = new Miembro();
                m.setIdMiembro(rs.getInt("id_miembro"));
                m.setNombre(rs.getString("nombre"));
                m.setTelefono(rs.getString("telefono"));
                m.setCorreo(rs.getString("correo"));
                m.setEstado(rs.getString("estado"));
                lista.add(m);
            }
        }
        return lista;
    }

    public Miembro obtenerPorId(int id) throws SQLException {
        String sql = "SELECT id_miembro, nombre, telefono, correo, estado FROM miembro WHERE id_miembro = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Miembro m = new Miembro();
                    m.setIdMiembro(rs.getInt("id_miembro"));
                    m.setNombre(rs.getString("nombre"));
                    m.setTelefono(rs.getString("telefono"));
                    m.setCorreo(rs.getString("correo"));
                    m.setEstado(rs.getString("estado"));
                    return m;
                }
            }
        }
        return null;
    }

    public boolean insertar(Miembro m) throws SQLException {
        String sql = "INSERT INTO miembro (nombre, telefono, correo, estado) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getTelefono());
            ps.setString(3, m.getCorreo());
            ps.setString(4, m.getEstado());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Miembro m) throws SQLException {
        String sql = "UPDATE miembro SET nombre = ?, telefono = ?, correo = ?, estado = ? WHERE id_miembro = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getTelefono());
            ps.setString(3, m.getCorreo());
            ps.setString(4, m.getEstado());
            ps.setInt(5, m.getIdMiembro());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM miembro WHERE id_miembro = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}