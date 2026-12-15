<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.gymbyte.model.Membresia" %>
<%@ include file="/WEB-INF/jsp/comun/encabezado.jsp" %>

<%
    String ctx = request.getContextPath();
    String baseUrl = ctx + "/membresias";
    List<Membresia> lista = (List<Membresia>) request.getAttribute("listaMembresias");
%>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Membresías</h2>
        <a href="<%= baseUrl %>?accion=nuevo" class="btn btn-primary">+ Agregar</a>
    </div>

    <table class="table table-bordered table-hover align-middle">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Precio</th>
                <th>Duración (días)</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            if (lista != null && !lista.isEmpty()) {
                for (Membresia m : lista) {
        %>
            <tr>
                <td><%= m.getIdMembresia() %></td>
                <td><%= m.getNombre() != null ? m.getNombre() : "" %></td>
                <td>₡<%= m.getPrecio() %></td>
                <td><%= m.getDuracionDias() %></td>
                <td>
                    <a href="<%= baseUrl %>?accion=editar&id=<%= m.getIdMembresia() %>"
                       class="btn btn-warning btn-sm">
                        Editar
                    </a>

                    <form action="<%= baseUrl %>" method="post"
                          style="display:inline;"
                          onsubmit="return confirm('¿Deseas eliminar esta membresía?');">
                        <input type="hidden" name="accion" value="eliminar">
                        <input type="hidden" name="id" value="<%= m.getIdMembresia() %>">
                        <button type="submit" class="btn btn-danger btn-sm">Eliminar</button>
                    </form>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="5" class="text-center">No hay membresías registradas.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>