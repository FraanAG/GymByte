package com.gymbyte.controller;

import com.gymbyte.config.Conexion;
import com.gymbyte.dao.UsuarioDAO;
import com.gymbyte.model.Usuario;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String usuario = request.getParameter("usuario");
        String clave = request.getParameter("clave");

        try (Connection con = Conexion.obtener()) {

            UsuarioDAO dao = new UsuarioDAO(con);
            Usuario u = dao.login(usuario, clave);

            if (u != null) {

                HttpSession session = request.getSession(true);
                session.setAttribute("usuario", u);

                String rol = (u.getRol() != null) ? u.getRol().trim().toUpperCase() : "";

                if ("ADMIN".equals(rol) || "ENTRENADOR".equals(rol) || "CLIENTE".equals(rol)) {
                    response.sendRedirect(request.getContextPath() + "/dashboard.jsp");
                } else {
                    response.sendRedirect(request.getContextPath() + "/dashboard.jsp");
                }

            } else {

                response.sendRedirect(request.getContextPath() + "/login.jsp?error=1");

            }

        } catch (SQLException e) {

            throw new ServletException(e);

        }
    }
}