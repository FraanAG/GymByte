<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.gymbyte.model.Miembro" %>
<%@ include file="/WEB-INF/jsp/comun/encabezado.jsp" %>

<%
    String ctx = request.getContextPath();
    String baseUrl = ctx + "/miembros";
    List<Miembro> lista = (List<Miembro>) request.getAttribute("listaMiembros");
%>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Miembros</h2>
        <a href="<%= baseUrl %>?accion=nuevo" class="btn btn-primary">+ Agregar</a>
    </div>

    <table class="table table-bordered table-hover align-middle">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Teléfono</th>
                <th>Correo</th>
                <th>Estado</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            if (lista != null && !lista.isEmpty()) {
                for (Miembro m : lista) {
                    String estado = (m != null && m.getEstado() != null) ? m.getEstado().trim() : "";
                    boolean activo = "ACTIVO".equalsIgnoreCase(estado);
        %>
            <tr>
                <td><%= m.getIdMiembro() %></td>
                <td><%= m.getNombre() != null ? m.getNombre() : "" %></td>
                <td><%= m.getTelefono() != null ? m.getTelefono() : "" %></td>
                <td><%= m.getCorreo() != null ? m.getCorreo() : "" %></td>
                <td>
                    <% if (activo) { %>
                        <span class="badge bg-success">Activo</span>
                    <% } else { %>
                        <span class="badge bg-secondary"><%= estado.isEmpty() ? "Inactivo" : estado %></span>
                    <% } %>
                </td>
                <td>
                    <a href="<%= baseUrl %>?accion=editar&id=<%= m.getIdMiembro() %>"
                       class="btn btn-warning btn-sm">
                        Editar
                    </a>

                    <form action="<%= baseUrl %>" method="post"
                          style="display:inline;"
                          onsubmit="return confirm('¿Deseas eliminar este miembro?');">
                        <input type="hidden" name="accion" value="eliminar">
                        <input type="hidden" name="id" value="<%= m.getIdMiembro() %>">
                        <button type="submit" class="btn btn-danger btn-sm">Eliminar</button>
                    </form>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="6" class="text-center">No hay miembros registrados.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>