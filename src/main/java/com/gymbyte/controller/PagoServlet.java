package com.gymbyte.controller;

import com.gymbyte.config.Conexion;
import com.gymbyte.dao.PagoDAO;
import com.gymbyte.model.Pago;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/pagos")
public class PagoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null || accion.isBlank()) {
            accion = "listar";
        }

        try (Connection con = Conexion.obtener()) {
            PagoDAO dao = new PagoDAO(con);

            switch (accion) {
                case "nuevo":
                    request.getRequestDispatcher("/WEB-INF/jsp/pagos/form.jsp")
                            .forward(request, response);
                    break;

                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Pago pago = dao.obtenerPorId(idEditar);
                    request.setAttribute("pago", pago);
                    request.getRequestDispatcher("/WEB-INF/jsp/pagos/form.jsp")
                            .forward(request, response);
                    break;

                default:
                    List<Pago> lista = dao.listar();
                    request.setAttribute("listaPagos", lista);
                    request.getRequestDispatcher("/WEB-INF/jsp/pagos/lista.jsp")
                            .forward(request, response);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        try (Connection con = Conexion.obtener()) {
            PagoDAO dao = new PagoDAO(con);

            if ("guardar".equals(accion)) {
                String idStr = request.getParameter("idPago");
                Pago p = new Pago();
                p.setIdMiembro(Integer.parseInt(request.getParameter("idMiembro")));
                p.setMonto(Double.parseDouble(request.getParameter("monto")));
                p.setFechaPago(request.getParameter("fechaPago"));

                if (idStr == null || idStr.isBlank()) {
                    dao.insertar(p);
                } else {
                    p.setIdPago(Integer.parseInt(idStr));
                    dao.actualizar(p);
                }
            } else if ("eliminar".equals(accion)) {
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar);
            }

            response.sendRedirect(request.getContextPath() + "/pagos");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}