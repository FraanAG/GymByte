<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.gymbyte.model.Rutina" %>
<%@ include file="/WEB-INF/jsp/comun/encabezado.jsp" %>

<%
    String ctx = request.getContextPath();
    String baseUrl = ctx + "/rutinas";
    List<Rutina> lista = (List<Rutina>) request.getAttribute("listaRutinas");
%>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Rutinas</h2>
        <a href="<%= baseUrl %>?accion=nuevo" class="btn btn-primary">+ Agregar</a>
    </div>

    <table class="table table-bordered table-hover align-middle">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Descripción</th>
                <th>Nivel</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            if (lista != null && !lista.isEmpty()) {
                for (Rutina r : lista) {
        %>
            <tr>
                <td><%= r.getIdRutina() %></td>
                <td><%= r.getNombre() != null ? r.getNombre() : "" %></td>
                <td><%= r.getDescripcion() != null ? r.getDescripcion() : "" %></td>
                <td><%= r.getNivel() != null ? r.getNivel() : "" %></td>
                <td>
                    <a href="<%= baseUrl %>?accion=editar&id=<%= r.getIdRutina() %>"
                       class="btn btn-warning btn-sm">
                        Editar
                    </a>

                    <form action="<%= baseUrl %>" method="post"
                          style="display:inline;"
                          onsubmit="return confirm('¿Deseas eliminar esta rutina?');">
                        <input type="hidden" name="accion" value="eliminar">
                        <input type="hidden" name="id" value="<%= r.getIdRutina() %>">
                        <button type="submit" class="btn btn-danger btn-sm">Eliminar</button>
                    </form>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="5" class="text-center">No hay rutinas registradas.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>