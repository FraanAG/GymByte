<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file="/WEB-INF/jsp/comun/encabezado.jsp"%>

<div class="container mt-4">

    <div class="p-5 mb-4 bg-light rounded-3 shadow">

        <div class="container-fluid py-3">

            <h1 class="display-5 fw-bold">
                🏋️ GymByte
            </h1>

            <p class="fs-5">
                Sistema de Gestión para Gimnasios
            </p>

            <p>
                Bienvenido:
                <strong>${sessionScope.usuario.nombre}</strong>
                (${sessionScope.usuario.rol})
            </p>

        </div>

    </div>

    <div class="row">

        <div class="col-md-3">

            <div class="card text-center shadow">

                <div class="card-body">

                    <h1>👥</h1>

                    <h5>Miembros</h5>

                    <h3>${totalMiembros}</h3>

                </div>

            </div>

        </div>

        <div class="col-md-3">

            <div class="card text-center shadow">

                <div class="card-body">

                    <h1>💳</h1>

                    <h5>Membresías</h5>

                    <h3>${totalMembresias}</h3>

                </div>

            </div>

        </div>

        <div class="col-md-3">

            <div class="card text-center shadow">

                <div class="card-body">

                    <h1>🏋️</h1>

                    <h5>Rutinas</h5>

                    <h3>${totalRutinas}</h3>

                </div>

            </div>

        </div>

        <div class="col-md-3">

            <div class="card text-center shadow">

                <div class="card-body">

                    <h1>💰</h1>

                    <h5>Ingresos</h5>

                    <h3>₡${totalIngresos}</h3>

                </div>

            </div>

        </div>

    </div>

</div>