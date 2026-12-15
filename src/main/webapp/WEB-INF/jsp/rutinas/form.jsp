<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="com.gymbyte.model.Rutina" %>
<%@ include file="/WEB-INF/jsp/comun/encabezado.jsp" %>

<%
    Rutina r = (Rutina) request.getAttribute("rutina");
    boolean editando = (r != null);
%>

<div class="container mt-4">
    <h2><%= editando ? "Editar Rutina" : "Nueva Rutina" %></h2>

    <form action="<%= request.getContextPath() %>/rutinas" method="post">
        <input type="hidden" name="accion" value="guardar">
        <% if (editando) { %>
            <input type="hidden" name="idRutina" value="<%= r.getIdRutina() %>">
        <% } %>

        <div class="mb-3">
            <label class="form-label">Nombre</label>
            <input type="text" name="nombre" class="form-control" required
                   value="<%= editando && r.getNombre() != null ? r.getNombre() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Descripción</label>
            <textarea name="descripcion" class="form-control" rows="3"><%= editando && r.getDescripcion() != null ? r.getDescripcion() : "" %></textarea>
        </div>

        <div class="mb-3">
            <label class="form-label">Nivel</label>
            <select name="nivel" class="form-select">
                <option value="BASICO" <%= (editando && "BASICO".equalsIgnoreCase(r.getNivel())) ? "selected" : "" %>>BASICO</option>
                <option value="INTERMEDIO" <%= (editando && "INTERMEDIO".equalsIgnoreCase(r.getNivel())) ? "selected" : "" %>>INTERMEDIO</option>
                <option value="AVANZADO" <%= (editando && "AVANZADO".equalsIgnoreCase(r.getNivel())) ? "selected" : "" %>>AVANZADO</option>
            </select>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="<%= request.getContextPath() %>/rutinas" class="btn btn-secondary">Cancelar</a>
    </form>
</div>