package com.gymbyte.filter;

import com.gymbyte.model.Usuario;
import java.io.IOException;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter("/*")
public class SecurityFilter extends HttpFilter {

    @Override
    protected void doFilter(HttpServletRequest req,
            HttpServletResponse resp,
            FilterChain chain)
            throws IOException, ServletException {

        String ruta = req.getServletPath();

        // Recursos públicos
        if (ruta.equals("/")
                || ruta.equals("/index.jsp")
                || ruta.equals("/login.jsp")
                || ruta.equals("/login")
                || ruta.equals("/error403.jsp")) {

            chain.doFilter(req, resp);
            return;
        }

        HttpSession sesion = req.getSession(false);

        Usuario usuario = (sesion == null)
                ? null
                : (Usuario) sesion.getAttribute("usuario");

        if (usuario == null) {

            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;

        }

        if (!"ADMIN".equals(usuario.getRol())
                && accesoRestringido(ruta, usuario.getRol())) {

            resp.sendRedirect(req.getContextPath()
                    + "/error403.jsp");

            return;
        }

        chain.doFilter(req, resp);

    }

    private boolean accesoRestringido(String ruta, String rol) {

        // ENTRENADOR
        if ("ENTRENADOR".equals(rol)) {

            if (ruta.equals("/usuarios")
                    || ruta.equals("/membresias")
                    || ruta.equals("/pagos")
                    || ruta.equals("/reportes")) {

                return true;

            }

            return false;
        }

        // CLIENTE
        if ("CLIENTE".equals(rol)) {

            if (ruta.equals("/usuarios")
                    || ruta.equals("/miembros")
                    || ruta.equals("/membresias")
                    || ruta.equals("/pagos")
                    || ruta.equals("/reportes")) {

                return true;
            }

            return false;
        }

        return false;
    }
}