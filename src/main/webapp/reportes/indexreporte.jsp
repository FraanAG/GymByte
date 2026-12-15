<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file="/WEB-INF/jsp/comun/encabezado.jsp"%>

<div class="container mt-4">

    <h2 class="mb-4">
        Reportes Generales
    </h2>

    <div class="row">

        <div class="col-md-3">

            <div class="card text-center shadow">

                <div class="card-body">

                    <h1>💰</h1>

                    <h5>Ingresos del Mes</h5>

                    <h3>
                        ₡ ${totalIngresos}
                    </h3>

                </div>

            </div>

        </div>

        <div class="col-md-3">

            <div class="card text-center shadow">

                <div class="card-body">

                    <h1>👥</h1>

                    <h5>Miembros</h5>

                    <h3>
                        ${totalMiembros}
                    </h3>

                </div>

            </div>

        </div>

        <div class="col-md-3">

            <div class="card text-center shadow">

                <div class="card-body">

                    <h1>💳</h1>

                    <h5>Membresías</h5>

                    <h3>
                        ${totalMembresias}
                    </h3>

                </div>

            </div>

        </div>

        <div class="col-md-3">

            <div class="card text-center shadow">

                <div class="card-body">


                    <h5>Rutinas</h5>

                    <h3>
                        ${totalRutinas}
                    </h3>

                </div>

            </div>

        </div>

    </div>

</div>