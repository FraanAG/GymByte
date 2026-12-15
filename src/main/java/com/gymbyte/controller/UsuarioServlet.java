package com.gymbyte.controller;

import com.gymbyte.config.Conexion;
import com.gymbyte.dao.UsuarioDAO;
import com.gymbyte.model.Usuario;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/usuarios")
public class UsuarioServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null || accion.isBlank()) {
            accion = "listar";
        }

        try (Connection con = Conexion.obtener()) {
            UsuarioDAO dao = new UsuarioDAO(con);

            switch (accion) {
                case "nuevo":
                    request.getRequestDispatcher("/WEB-INF/jsp/usuario/form.jsp")
                            .forward(request, response);
                    break;

                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Usuario usuario = dao.obtenerPorId(idEditar);
                    request.setAttribute("usuario", usuario);
                    request.getRequestDispatcher("/WEB-INF/jsp/usuario/form.jsp")
                            .forward(request, response);
                    break;

                default:
                    List<Usuario> lista = dao.listar();
                    request.setAttribute("listaUsuarios", lista);
                    request.getRequestDispatcher("/WEB-INF/jsp/usuario/lista.jsp")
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
            UsuarioDAO dao = new UsuarioDAO(con);

            if ("guardar".equals(accion)) {
                String idStr = request.getParameter("idUsuario");
                String estado = request.getParameter("estado");
                if (estado == null || estado.isBlank()) {
                    estado = "ACTIVO";
                } else {
                    estado = estado.trim().toUpperCase();
                }

                Usuario u = new Usuario();
                u.setNombre(request.getParameter("nombre"));
                u.setUsuario(request.getParameter("usuario"));
                u.setClave(request.getParameter("clave"));
                u.setRol(request.getParameter("rol"));
                u.setEstado(estado);

                if (idStr == null || idStr.isBlank()) {
                    dao.insertar(u);
                } else {
                    u.setIdUsuario(Integer.parseInt(idStr));
                    dao.actualizar(u);
                }
            } else if ("eliminar".equals(accion)) {
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar);
            }

            response.sendRedirect(request.getContextPath() + "/usuarios");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}