<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>LoginPetStore here</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css" />
<script
	src="https://cdn.jsdelivr.net/npm/jquery@3.7.1/dist/jquery.slim.min.js"></script>
<script
	src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>
<link rel="stylesheet" href="../Style.css" />
</head>
<body class="d-flex justify-content-center align-items-center vh-100 bg-light">
    <div class="card shadow p-4 rounded-4" style="width: 400px;">
        <div class="text-center mb-3">
            <h2 class="fw-bold text-primary">Iniciar Sesión</h2>
        </div>

        <form action="LoginServlet" method="post">
            <div class="mb-3">
                <label class="form-label">Usuario:</label>
                <input type="text" name="usuario" class="form-control" placeholder="Ingrese su usuario" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Contraseña:</label>
                <input type="password" name="contrasena" class="form-control" placeholder="Ingrese su contraseña" required>
            </div>

            <div class="d-grid mb-3">
                <input type="submit" value="Ingresar" class="btn btn-primary">
            </div>
        </form>

        <p class="text-danger text-center">${error}</p>

        <div class="text-center mt-3">
            <a href="index.jsp" class="btn btn-outline-secondary btn-sm">Volver</a>
        </div>
    </div>
</body>
</html>