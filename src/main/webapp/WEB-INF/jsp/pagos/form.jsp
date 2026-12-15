<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="com.gymbyte.model.Pago" %>
<%@ include file="/WEB-INF/jsp/comun/encabezado.jsp" %>

<%
    Pago p = (Pago) request.getAttribute("pago");
    boolean editando = (p != null);
%>

<div class="container mt-4">
    <h2><%= editando ? "Editar Pago" : "Nuevo Pago" %></h2>

    <form action="<%= request.getContextPath() %>/pagos" method="post">
        <input type="hidden" name="accion" value="guardar">
        <% if (editando) { %>
            <input type="hidden" name="idPago" value="<%= p.getIdPago() %>">
        <% } %>

        <div class="mb-3">
            <label class="form-label">ID Miembro</label>
            <input type="number" name="idMiembro" class="form-control" required
                   value="<%= editando ? p.getIdMiembro() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Monto</label>
            <input type="number" step="0.01" name="monto" class="form-control" required
                   value="<%= editando ? p.getMonto() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Fecha de Pago</label>
            <input type="date" name="fechaPago" class="form-control" required
                   value="<%= editando && p.getFechaPago() != null ? p.getFechaPago() : "" %>">
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="<%= request.getContextPath() %>/pagos" class="btn btn-secondary">Cancelar</a>
    </form>
</div>