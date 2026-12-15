package com.gymbyte.controller;

import com.gymbyte.config.Conexion;
import com.gymbyte.dao.ReporteDAO;
import java.io.IOException;
import java.sql.Connection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/reportes")
public class ReporteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            Connection con = Conexion.obtener();

            ReporteDAO dao = new ReporteDAO(con);

            request.setAttribute(
                    "totalIngresos",
                    dao.totalIngresosMes());

            request.setAttribute(
                    "totalMiembros",
                    dao.totalMiembros());

            request.setAttribute(
                    "totalMembresias",
                    dao.totalMembresias());

            request.setAttribute(
                    "totalRutinas",
                    dao.totalRutinas());

            request.getRequestDispatcher("/reportes/indexreporte.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            throw new ServletException(e);

        }

    }
}
