<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>

<html>
    <head>

        <meta charset="UTF-8">
        <title>GymByte - Login</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
              rel="stylesheet">

    </head>


    <body class="bg-light">

        <div class="container">

            <div class="row justify-content-center mt-5">

                <div class="col-md-4">

                    <div class="card shadow">

                        <div class="card-header text-center">

                            <h3>GymByte</h3>

                        </div>

                        <div class="card-body">

                            <%
                                if (request.getParameter("error") != null) {
                            %>

                            <div class="alert alert-danger">

                                Usuario o contraseña incorrectos

                            </div>

                            <%
                                }
                            %>

                            <form action="login" method="post">

                                <input type="text"
                                       name="usuario"
                                       class="form-control">

                                <input type="password"
                                       name="clave"
                                       class="form-control">

                                <button type="submit">
                                    Iniciar Sesión
                                </button>

                            </form>

                        </div>

                    </div>

                </div>

            </div>

        </div>

    </body>
</html>