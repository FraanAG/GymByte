<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>

        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>GymByte</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <style>

            body{
                background: linear-gradient(135deg,#0f172a,#1e293b);
                min-height: 100vh;
            }

            .hero{
                margin-top: 80px;
            }

            .card-gym{
                border-radius: 20px;
                border: none;
            }

            .logo{
                font-size: 5rem;
            }

            .titulo{
                color: #22c55e;
                font-weight: bold;
            }

        </style>

    </head>

    <body>

        <div class="container hero">

            <div class="row justify-content-center">

                <div class="col-md-8">

                    <div class="card card-gym shadow-lg">

                        <div class="card-body text-center p-5">

                            <div class="logo">
                            </div>

                            <h1 class="display-3 titulo">
                                GymByte
                            </h1>

                            <p class="lead">

                                Bienvenido a la base de datos GymByte

                            </p>

                            <hr>

                            <p class="fs-5">

                                Administra miembros, membresías,
                                rutinas de entrenamiento, pagos,
                                usuarios y reportes desde una sola
                                plataforma.

                            </p>

                            <div class="mt-4">

                                <a href="login.jsp"
                                   class="btn btn-success btn-lg">

                                    Iniciar Sesión

                                </a>

                            </div>

                        </div>

                    </div>

                </div>

            </div>

        </div>

    </body>
</html>