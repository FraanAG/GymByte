<%@page contentType="text/html" pageEncoding="UTF-8"%>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">

    <div class="container">

        <a class="navbar-brand"
           href="${pageContext.request.contextPath}/dashboard.jsp">

            GymByte

        </a>

        <ul class="navbar-nav me-auto">

            <li class="nav-item">
                <a class="nav-link"
                   href="${pageContext.request.contextPath}/usuarios">
                    Usuarios
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link"
                   href="${pageContext.request.contextPath}/miembros">
                    Miembros
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link"
                   href="${pageContext.request.contextPath}/membresias">
                    Membresías
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link"
                   href="${pageContext.request.contextPath}/rutinas">
                    Rutinas
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link"
                   href="${pageContext.request.contextPath}/pagos">
                    Pagos
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link"
                   href="${pageContext.request.contextPath}/reportes">
                    Reportes
                </a>
            </li>

        </ul>

        <span class="navbar-text text-white me-3">

            Bienvenido:

            ${sessionScope.usuario.nombre}

            (

            ${sessionScope.usuario.rol}

            )

        </span>

        <a class="btn btn-outline-light"
           href="${pageContext.request.contextPath}/logout">

            Salir

        </a>

    </div>

</nav>