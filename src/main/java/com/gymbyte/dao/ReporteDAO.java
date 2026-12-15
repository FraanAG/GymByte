package com.gymbyte.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReporteDAO {

    private Connection con;

    public ReporteDAO(Connection con) {
        this.con = con;
    }

    public double totalIngresosMes() {

        double total = 0;

        try {

            String sql = "SELECT IFNULL(SUM(monto),0) total "
                    + "FROM pago "
                    + "WHERE MONTH(fecha_pago)=MONTH(CURDATE()) "
                    + "AND YEAR(fecha_pago)=YEAR(CURDATE())";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (Exception e) {
        }

        return total;
    }

    public int totalMiembros() {

        int total = 0;

        try {

            String sql = "SELECT COUNT(*) total FROM miembro";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getInt("total");
            }

        } catch (Exception e) {
        }

        return total;
    }

    public int totalMembresias() {

        int total = 0;

        try {

            String sql = "SELECT COUNT(*) total FROM membresia";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getInt("total");
            }

        } catch (Exception e) {
        }

        return total;
    }

    public int totalRutinas() {

        int total = 0;

        try {

            String sql = "SELECT COUNT(*) total FROM rutina";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getInt("total");
            }

        } catch (Exception e) {
        }

        return total;
    }

}
