package com.gymbyte.controller;

import com.gymbyte.config.Conexion;
import com.gymbyte.dao.MembresiaDAO;
import com.gymbyte.model.Membresia;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/membresias")
public class MembresiaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null || accion.isBlank()) {
            accion = "listar";
        }

        try (Connection con = Conexion.obtener()) {
            MembresiaDAO dao = new MembresiaDAO(con);

            switch (accion) {
                case "nuevo":
                    request.getRequestDispatcher("/WEB-INF/jsp/membresias/form.jsp")
                            .forward(request, response);
                    break;

                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Membresia membresia = dao.obtenerPorId(idEditar);
                    request.setAttribute("membresia", membresia);
                    request.getRequestDispatcher("/WEB-INF/jsp/membresias/form.jsp")
                            .forward(request, response);
                    break;

                default:
                    List<Membresia> lista = dao.listar();
                    request.setAttribute("listaMembresias", lista);
                    request.getRequestDispatcher("/WEB-INF/jsp/membresias/lista.jsp")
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
            MembresiaDAO dao = new MembresiaDAO(con);

            if ("guardar".equals(accion)) {
                String idStr = request.getParameter("idMembresia");
                Membresia m = new Membresia();
                m.setNombre(request.getParameter("nombre"));
                m.setPrecio(Double.parseDouble(request.getParameter("precio")));
                m.setDuracionDias(Integer.parseInt(request.getParameter("duracionDias")));

                if (idStr == null || idStr.isBlank()) {
                    dao.insertar(m);
                } else {
                    m.setIdMembresia(Integer.parseInt(idStr));
                    dao.actualizar(m);
                }
            } else if ("eliminar".equals(accion)) {
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar);
            }

            response.sendRedirect(request.getContextPath() + "/membresias");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}