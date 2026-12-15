package com.gymbyte.controller;

import com.gymbyte.config.Conexion;
import com.gymbyte.dao.MiembroDAO;
import com.gymbyte.model.Miembro;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/miembros")
public class MiembroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null || accion.isBlank()) {
            accion = "listar";
        }

        try (Connection con = Conexion.obtener()) {
            MiembroDAO dao = new MiembroDAO(con);

            switch (accion) {
                case "nuevo":
                    request.getRequestDispatcher("/WEB-INF/jsp/miembros/form.jsp")
                            .forward(request, response);
                    break;

                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Miembro miembro = dao.obtenerPorId(idEditar);
                    request.setAttribute("miembro", miembro);
                    request.getRequestDispatcher("/WEB-INF/jsp/miembros/form.jsp")
                            .forward(request, response);
                    break;

                default:
                    List<Miembro> lista = dao.listar();
                    request.setAttribute("listaMiembros", lista);
                    request.getRequestDispatcher("/WEB-INF/jsp/miembros/lista.jsp")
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
            MiembroDAO dao = new MiembroDAO(con);

            if ("guardar".equals(accion)) {
                String idStr = request.getParameter("idMiembro");
                String estado = request.getParameter("estado");
                if (estado == null || estado.isBlank()) {
                    estado = "ACTIVO";
                } else {
                    estado = estado.trim().toUpperCase();
                }

                Miembro m = new Miembro();
                m.setNombre(request.getParameter("nombre"));
                m.setTelefono(request.getParameter("telefono"));
                m.setCorreo(request.getParameter("correo"));
                m.setEstado(estado);

                if (idStr == null || idStr.isBlank()) {
                    dao.insertar(m);
                } else {
                    m.setIdMiembro(Integer.parseInt(idStr));
                    dao.actualizar(m);
                }
            } else if ("eliminar".equals(accion)) {
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar);
            }

            response.sendRedirect(request.getContextPath() + "/miembros");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}