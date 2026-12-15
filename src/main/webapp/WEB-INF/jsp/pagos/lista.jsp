<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.gymbyte.model.Pago" %>
<%@ include file="/WEB-INF/jsp/comun/encabezado.jsp" %>

<%
    String ctx = request.getContextPath();
    String baseUrl = ctx + "/pagos";
    List<Pago> lista = (List<Pago>) request.getAttribute("listaPagos");
%>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Pagos</h2>
        <a href="<%= baseUrl %>?accion=nuevo" class="btn btn-primary">+ Agregar</a>
    </div>

    <table class="table table-bordered table-hover align-middle">
        <thead>
            <tr>
                <th>ID Pago</th>
                <th>ID Miembro</th>
                <th>Monto</th>
                <th>Fecha Pago</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            if (lista != null && !lista.isEmpty()) {
                for (Pago p : lista) {
        %>
            <tr>
                <td><%= p.getIdPago() %></td>
                <td><%= p.getIdMiembro() %></td>
                <td>₡<%= p.getMonto() %></td>
                <td><%= p.getFechaPago() != null ? p.getFechaPago() : "" %></td>
                <td>
                    <a href="<%= baseUrl %>?accion=editar&id=<%= p.getIdPago() %>"
                       class="btn btn-warning btn-sm">
                        Editar
                    </a>

                    <form action="<%= baseUrl %>" method="post"
                          style="display:inline;"
                          onsubmit="return confirm('¿Deseas eliminar este pago?');">
                        <input type="hidden" name="accion" value="eliminar">
                        <input type="hidden" name="id" value="<%= p.getIdPago() %>">
                        <button type="submit" class="btn btn-danger btn-sm">Eliminar</button>
                    </form>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="5" class="text-center">
                    No hay pagos registrados (<%= lista == null ? "listaPagos es null" : "listaPagos vacia" %>).
                </td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>