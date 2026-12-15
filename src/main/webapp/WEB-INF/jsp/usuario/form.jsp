<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="com.gymbyte.model.Usuario" %>
<%@ include file="/WEB-INF/jsp/comun/encabezado.jsp" %>

<%
    Usuario u = (Usuario) request.getAttribute("usuario");
    boolean editando = (u != null);
    String estadoActual = (editando && u.getEstado() != null && !u.getEstado().isBlank())
            ? u.getEstado().trim().toUpperCase()
            : "ACTIVO";
%>

<div class="container mt-4">
    <h2><%= editando ? "Editar Usuario" : "Nuevo Usuario" %></h2>

    <form action="<%= request.getContextPath() %>/usuarios" method="post">
        <input type="hidden" name="accion" value="guardar">
        <% if (editando) { %>
            <input type="hidden" name="idUsuario" value="<%= u.getIdUsuario() %>">
        <% } %>

        <div class="mb-3">
            <label class="form-label">Nombre</label>
            <input type="text" name="nombre" class="form-control" required
                   value="<%= editando && u.getNombre() != null ? u.getNombre() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Usuario</label>
            <input type="text" name="usuario" class="form-control" required
                   value="<%= editando && u.getUsuario() != null ? u.getUsuario() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Clave</label>
            <input type="password" name="clave" class="form-control" required
                   value="<%= editando && u.getClave() != null ? u.getClave() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Rol</label>
            <select name="rol" class="form-select">
                <option value="ADMIN" <%= (editando && "ADMIN".equalsIgnoreCase(u.getRol())) ? "selected" : "" %>>ADMIN</option>
                <option value="RECEPCION" <%= (editando && "RECEPCION".equalsIgnoreCase(u.getRol())) ? "selected" : "" %>>RECEPCION</option>
                <option value="ENTRENADOR" <%= (editando && "ENTRENADOR".equalsIgnoreCase(u.getRol())) ? "selected" : "" %>>ENTRENADOR</option>
            </select>
        </div>

        <div class="mb-3">
            <label class="form-label">Estado</label>
            <select name="estado" class="form-select">
                <option value="ACTIVO" <%= "ACTIVO".equalsIgnoreCase(estadoActual) ? "selected" : "" %>>ACTIVO</option>
                <option value="INACTIVO" <%= "INACTIVO".equalsIgnoreCase(estadoActual) ? "selected" : "" %>>INACTIVO</option>
            </select>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="<%= request.getContextPath() %>/usuarios" class="btn btn-secondary">Cancelar</a>
    </form>
</div>