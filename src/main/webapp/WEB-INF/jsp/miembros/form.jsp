<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="com.gymbyte.model.Miembro" %>
<%@ include file="/WEB-INF/jsp/comun/encabezado.jsp" %>

<%
    Miembro m = (Miembro) request.getAttribute("miembro");
    boolean editando = (m != null);
    String estadoActual = (editando && m.getEstado() != null && !m.getEstado().isBlank())
            ? m.getEstado().trim().toUpperCase()
            : "ACTIVO";
%>

<div class="container mt-4">
    <h2><%= editando ? "Editar Miembro" : "Nuevo Miembro" %></h2>

    <form action="<%= request.getContextPath() %>/miembros" method="post">
        <input type="hidden" name="accion" value="guardar">
        <% if (editando) { %>
            <input type="hidden" name="idMiembro" value="<%= m.getIdMiembro() %>">
        <% } %>

        <div class="mb-3">
            <label class="form-label">Nombre</label>
            <input type="text" name="nombre" class="form-control" required
                   value="<%= editando && m.getNombre() != null ? m.getNombre() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Teléfono</label>
            <input type="text" name="telefono" class="form-control"
                   value="<%= editando && m.getTelefono() != null ? m.getTelefono() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Correo</label>
            <input type="email" name="correo" class="form-control"
                   value="<%= editando && m.getCorreo() != null ? m.getCorreo() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Estado</label>
            <select name="estado" class="form-select">
                <option value="ACTIVO" <%= "ACTIVO".equalsIgnoreCase(estadoActual) ? "selected" : "" %>>ACTIVO</option>
                <option value="INACTIVO" <%= "INACTIVO".equalsIgnoreCase(estadoActual) ? "selected" : "" %>>INACTIVO</option>
            </select>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="<%= request.getContextPath() %>/miembros" class="btn btn-secondary">Cancelar</a>
    </form>
</div>