package com.gymbyte.controller;

import com.gymbyte.config.Conexion;
import com.gymbyte.dao.RutinaDAO;
import com.gymbyte.model.Rutina;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/rutinas")
public class RutinaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null || accion.isBlank()) {
            accion = "listar";
        }

        try (Connection con = Conexion.obtener()) {
            RutinaDAO dao = new RutinaDAO(con);

            switch (accion) {
                case "nuevo":
                    request.getRequestDispatcher("/WEB-INF/jsp/rutinas/form.jsp")
                            .forward(request, response);
                    break;

                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Rutina rutina = dao.obtenerPorId(idEditar);
                    request.setAttribute("rutina", rutina);
                    request.getRequestDispatcher("/WEB-INF/jsp/rutinas/form.jsp")
                            .forward(request, response);
                    break;

                default:
                    List<Rutina> lista = dao.listar();
                    request.setAttribute("listaRutinas", lista);
                    request.getRequestDispatcher("/WEB-INF/jsp/rutinas/lista.jsp")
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
            RutinaDAO dao = new RutinaDAO(con);

            if ("guardar".equals(accion)) {
                String idStr = request.getParameter("idRutina");
                Rutina r = new Rutina();
                r.setNombre(request.getParameter("nombre"));
                r.setDescripcion(request.getParameter("descripcion"));
                r.setNivel(request.getParameter("nivel"));

                if (idStr == null || idStr.isBlank()) {
                    dao.insertar(r);
                } else {
                    r.setIdRutina(Integer.parseInt(idStr));
                    dao.actualizar(r);
                }
            } else if ("eliminar".equals(accion)) {
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar);
            }

            response.sendRedirect(request.getContextPath() + "/rutinas");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}