<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="com.gymbyte.model.Membresia" %>
<%@ include file="/WEB-INF/jsp/comun/encabezado.jsp" %>

<%
    Membresia mem = (Membresia) request.getAttribute("membresia");
    boolean editando = (mem != null);
%>

<div class="container mt-4">
    <h2><%= editando ? "Editar Membresía" : "Nueva Membresía" %></h2>

    <form action="<%= request.getContextPath() %>/membresias" method="post">
        <input type="hidden" name="accion" value="guardar">
        <% if (editando) { %>
            <input type="hidden" name="idMembresia" value="<%= mem.getIdMembresia() %>">
        <% } %>

        <div class="mb-3">
            <label class="form-label">Nombre</label>
            <input type="text" name="nombre" class="form-control" required
                   value="<%= editando && mem.getNombre() != null ? mem.getNombre() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Precio</label>
            <input type="number" step="0.01" name="precio" class="form-control" required
                   value="<%= editando ? mem.getPrecio() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Duración (días)</label>
            <input type="number" name="duracionDias" class="form-control" required
                   value="<%= editando ? mem.getDuracionDias() : "" %>">
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="<%= request.getContextPath() %>/membresias" class="btn btn-secondary">Cancelar</a>
    </form>
</div>