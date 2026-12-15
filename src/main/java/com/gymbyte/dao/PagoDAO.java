package com.gymbyte.dao;

import com.gymbyte.model.Pago;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PagoDAO {

    private final Connection con;

    public PagoDAO(Connection con) {
        this.con = con;
    }

    private Set<String> obtenerColumnas(ResultSet rs) throws SQLException {
        Set<String> cols = new HashSet<>();
        ResultSetMetaData meta = rs.getMetaData();
        for (int i = 1; i <= meta.getColumnCount(); i++) {
            cols.add(meta.getColumnLabel(i).toLowerCase());
        }
        return cols;
    }

    private Pago mapearPago(ResultSet rs, Set<String> cols) throws SQLException {
        Pago p = new Pago();

        if (cols.contains("id_pago")) {
            p.setIdPago(rs.getInt("id_pago"));
        } else if (cols.contains("id")) {
            p.setIdPago(rs.getInt("id"));
        }

        if (cols.contains("id_miembro")) {
            p.setIdMiembro(rs.getInt("id_miembro"));
        }

        if (cols.contains("monto")) {
            p.setMonto(rs.getDouble("monto"));
        }

        if (cols.contains("fecha_pago")) {
            p.setFechaPago(rs.getString("fecha_pago"));
        } else if (cols.contains("fecha")) {
            p.setFechaPago(rs.getString("fecha"));
        }

        return p;
    }

    public List<Pago> listar() throws SQLException {
        List<Pago> lista = new ArrayList<>();
        String sql = "SELECT * FROM pago";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            Set<String> cols = obtenerColumnas(rs);
            while (rs.next()) {
                lista.add(mapearPago(rs, cols));
            }
        }
        return lista;
    }

    public Pago obtenerPorId(int id) throws SQLException {
        String sql = "SELECT * FROM pago WHERE id_pago = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Set<String> cols = obtenerColumnas(rs);
                    return mapearPago(rs, cols);
                }
            }
        }
        return null;
    }

    public boolean insertar(Pago p) throws SQLException {
        String sql = "INSERT INTO pago (id_miembro, monto, fecha_pago) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getIdMiembro());
            ps.setDouble(2, p.getMonto());
            ps.setString(3, p.getFechaPago());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Pago p) throws SQLException {
        String sql = "UPDATE pago SET id_miembro = ?, monto = ?, fecha_pago = ? WHERE id_pago = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getIdMiembro());
            ps.setDouble(2, p.getMonto());
            ps.setString(3, p.getFechaPago());
            ps.setInt(4, p.getIdPago());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM pago WHERE id_pago = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}