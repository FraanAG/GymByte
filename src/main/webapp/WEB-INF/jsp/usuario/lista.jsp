<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.gymbyte.model.Usuario" %>
<%@ include file="/WEB-INF/jsp/comun/encabezado.jsp" %>

<%
    String ctx = request.getContextPath();
    String baseUrl = ctx + "/usuarios";
    List<Usuario> lista = (List<Usuario>) request.getAttribute("listaUsuarios");
%>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Usuarios</h2>
        <a href="<%= baseUrl %>?accion=nuevo" class="btn btn-primary">+ Agregar</a>
    </div>

    <table class="table table-bordered table-hover align-middle">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Usuario</th>
                <th>Rol</th>
                <th>Estado</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            if (lista != null && !lista.isEmpty()) {
                for (Usuario u : lista) {
                    String estado = (u != null && u.getEstado() != null) ? u.getEstado().trim() : "";
                    boolean activo = "ACTIVO".equalsIgnoreCase(estado);
        %>
            <tr>
                <td><%= u.getIdUsuario() %></td>
                <td><%= u.getNombre() != null ? u.getNombre() : "" %></td>
                <td><%= u.getUsuario() != null ? u.getUsuario() : "" %></td>
                <td><%= u.getRol() != null ? u.getRol() : "" %></td>
                <td>
                    <% if (activo) { %>
                        <span class="badge bg-success">ACTIVO</span>
                    <% } else { %>
                        <span class="badge bg-secondary"><%= estado.isEmpty() ? "INACTIVO" : estado %></span>
                    <% } %>
                </td>
                <td>
                    <a href="<%= baseUrl %>?accion=editar&id=<%= u.getIdUsuario() %>"
                       class="btn btn-warning btn-sm">
                        Editar
                    </a>

                    <form action="<%= baseUrl %>" method="post"
                          style="display:inline;"
                          onsubmit="return confirm('¿Deseas eliminar este usuario?');">
                        <input type="hidden" name="accion" value="eliminar">
                        <input type="hidden" name="id" value="<%= u.getIdUsuario() %>">
                        <button type="submit" class="btn btn-danger btn-sm">Eliminar</button>
                    </form>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="6" class="text-center">No hay usuarios registrados.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>