package com.gymbyte.dao;

import com.gymbyte.model.Membresia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MembresiaDAO {

    private final Connection con;

    public MembresiaDAO(Connection con) {
        this.con = con;
    }

    public List<Membresia> listar() throws SQLException {
        List<Membresia> lista = new ArrayList<>();
        String sql = "SELECT id_membresia, nombre, precio, duracion_dias FROM membresia";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Membresia m = new Membresia();
                m.setIdMembresia(rs.getInt("id_membresia"));
                m.setNombre(rs.getString("nombre"));
                m.setPrecio(rs.getDouble("precio"));
                m.setDuracionDias(rs.getInt("duracion_dias"));
                lista.add(m);
            }
        }
        return lista;
    }

    public Membresia obtenerPorId(int id) throws SQLException {
        String sql = "SELECT id_membresia, nombre, precio, duracion_dias FROM membresia WHERE id_membresia = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Membresia m = new Membresia();
                    m.setIdMembresia(rs.getInt("id_membresia"));
                    m.setNombre(rs.getString("nombre"));
                    m.setPrecio(rs.getDouble("precio"));
                    m.setDuracionDias(rs.getInt("duracion_dias"));
                    return m;
                }
            }
        }
        return null;
    }

    public boolean insertar(Membresia m) throws SQLException {
        String sql = "INSERT INTO membresia (nombre, precio, duracion_dias) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setDouble(2, m.getPrecio());
            ps.setInt(3, m.getDuracionDias());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Membresia m) throws SQLException {
        String sql = "UPDATE membresia SET nombre = ?, precio = ?, duracion_dias = ? WHERE id_membresia = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setDouble(2, m.getPrecio());
            ps.setInt(3, m.getDuracionDias());
            ps.setInt(4, m.getIdMembresia());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM membresia WHERE id_membresia = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}