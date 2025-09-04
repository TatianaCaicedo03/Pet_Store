
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<link rel="stylesheet" href="" />
<title>PetStore</title>


</head>
<body>

	<style>
/* Fondo de la página */
.log {
	background-image: url('img/Fondo1.png');
	background-size: cover; /* cubre todo */
	background-position: center;
	background-repeat: no-repeat;
	background-attachment: fixed;
	font-family: Arial, sans-serif;
	min-height: 100vh; /* altura total de pantalla */
	display: flex;
	justify-content: center;
	align-items: center;
	flex-direction: column; /* organiza vertical */
	text-align: center;
}

/* Logo */
.logo-img {
	width: 160px;
	height: 160px;
	border-radius: 50%; /* redondeado opcional */
	margin-bottom: 20px;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3); /* efecto sombra */
}

/* Título */
h3 {
	color: #fff; /* texto blanco sobre fondo */
	margin-bottom: 20px;
	text-shadow: 2px 2px 5px rgba(0, 0, 0, 0.7);
}

/* Link estilizado como botón */
.FORM a {
	text-decoration: none;
	background-color: #ff9800;
	color: white;
	padding: 12px 24px;
	border-radius: 25px;
	font-size: 16px;
	font-weight: bold;
	transition: background 0.3s;
}

.FORM a:hover {
	background-color: #e68900;
}
</style>

	<div class="log">
		<img src="img/WhatsApp Image 2025-08-03 at 1.37.26 AM.jpeg"
			alt="PetStore Logo" class="logo-img">
		<h3>Bienvenidos a nuestra tienda de mascotas</h3>
		<div class="FORM">
			<a href="Login.jsp">INGRESAR AL SISTEMA.</a>
		</div>
	</div>



</body>
</html>