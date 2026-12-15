package com.gymbyte.dao;

import com.gymbyte.model.Rutina;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RutinaDAO {

    private final Connection con;

    public RutinaDAO(Connection con) {
        this.con = con;
    }

    public List<Rutina> listar() throws SQLException {
        List<Rutina> lista = new ArrayList<>();
        String sql = "SELECT id_rutina, nombre, descripcion, nivel FROM rutina";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Rutina r = new Rutina();
                r.setIdRutina(rs.getInt("id_rutina"));
                r.setNombre(rs.getString("nombre"));
                r.setDescripcion(rs.getString("descripcion"));
                r.setNivel(rs.getString("nivel"));
                lista.add(r);
            }
        }
        return lista;
    }

    public Rutina obtenerPorId(int id) throws SQLException {
        String sql = "SELECT id_rutina, nombre, descripcion, nivel FROM rutina WHERE id_rutina = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Rutina r = new Rutina();
                    r.setIdRutina(rs.getInt("id_rutina"));
                    r.setNombre(rs.getString("nombre"));
                    r.setDescripcion(rs.getString("descripcion"));
                    r.setNivel(rs.getString("nivel"));
                    return r;
                }
            }
        }
        return null;
    }

    public boolean insertar(Rutina r) throws SQLException {
        String sql = "INSERT INTO rutina (nombre, descripcion, nivel) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getNombre());
            ps.setString(2, r.getDescripcion());
            ps.setString(3, r.getNivel());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Rutina r) throws SQLException {
        String sql = "UPDATE rutina SET nombre = ?, descripcion = ?, nivel = ? WHERE id_rutina = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getNombre());
            ps.setString(2, r.getDescripcion());
            ps.setString(3, r.getNivel());
            ps.setInt(4, r.getIdRutina());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM rutina WHERE id_rutina = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}