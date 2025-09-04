<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>PetStore</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css" />
<script
	src="https://cdn.jsdelivr.net/npm/jquery@3.7.1/dist/jquery.slim.min.js"></script>
<script
	src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>
<link rel="stylesheet" href="Styleclass.css" />
</head>
<body class="bg-light">
    <div class="container py-4">
        <div class="mb-3">
            <a href="../index.jsp" class="btn btn-outline-primary">⬅ Volver</a>
        </div>

        <h2 class="text-center text-primary fw-bold mb-4">⚙ Configuración de Registros</h2>

        <!-- Registrar producto -->
        <div class="card shadow-sm mb-4 rounded-4">
            <div class="card-header bg-primary text-white fw-bold">
                Registrar Producto
            </div>
            
            <div class="card-body">
                <form action="../ProductoServlet" method="post">
                    <div class="mb-3">
                    
                        <label for="codigo_barras" class="form-label">Código de barras</label>
                        <input type="number" id="codigo_barras" name="codigo_barras" class="form-control" required>
                    </div>
                    
                    <div class="mb-3">
                        <label for="nombre_producto" class="form-label">Nombre del Producto</label>
                        <input type="text" id="nombre_producto" name="nombre_producto" class="form-control" required>
                    </div>
                    
                    <div class="mb-3">
                        <label for="marca" class="form-label">Marca del Producto</label>
                        <input type="text" id="marca" name="marca" class="form-control" required>
                    </div>
                    
                    <div class="mb-3">
                        <label for="precio" class="form-label">Precio</label>
                        <input type="text" id="precio" name="precio" class="form-control" required>
                    </div>
                    
                    <div class="d-flex justify-content-between">
                        <button type="submit" class="btn btn-success">Registrar</button>
                        <button type="reset" class="btn btn-outline-secondary">Limpiar</button>
                    </div>
                    
                
               </form>
            </div>
        </div>

        <!-- Eliminar producto -->
        <div class="card shadow-sm mb-4 rounded-4">
            <div class="card-header bg-danger text-white fw-bold">
                Eliminar Producto
            </div>
            <div class="card-body">
                <form action="../EliminarProducto" method="post">
                    <div class="mb-3">
                        <label for="codigo_barras" class="form-label">Código de barras</label>
                        <input type="number" name="codigo_barras" id="codigo_barras" class="form-control" required>
                    </div>
                    <div class="d-flex justify-content-between">
                        <button type="submit" class="btn btn-danger">Eliminar</button>
                        <button type="reset" class="btn btn-outline-secondary">Limpiar</button>
                    </div>
                </form>
            </div>
        </div>

        <!-- Actualizar producto -->
        <div class="card shadow-sm mb-4 rounded-4">
            <div class="card-header bg-warning text-dark fw-bold">
                Actualizar Producto
            </div>
            <div class="card-body">
                <form action="../ActualizarProductoServlet" method="POST">
                    <div class="mb-3">
                        <label for="codigo_barras" class="form-label">Código de barras</label>
                        <input type="number" name="codigo_barras" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label for="nombre_producto" class="form-label">Nombre del Producto</label>
                        <input type="text" name="nombre_producto" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label for="marca" class="form-label">Marca</label>
                        <input type="text" name="marca" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label for="precio" class="form-label">Precio</label>
                        <input type="text" name="precio" class="form-control" required>
                    </div>
                    <button type="submit" class="btn btn-warning text-white">Actualizar</button>
                </form>
            </div>
        </div>

        <!-- Buscar producto -->
        <div class="card shadow-sm mb-4 rounded-4">
            <div class="card-header bg-info text-white fw-bold">
                Buscar Producto
            </div>
            <div class="card-body">
                <form action="../buscarProducto" method="get">
                    <div class="mb-3">
                        <label for="codigo_barras" class="form-label">Código de barras</label>
                        <input type="text" name="codigo_barras" class="form-control" required>
                    </div>
                    <button type="submit" class="btn btn-info text-white">Buscar</button>
                </form>
            </div>
        </div>

        <!-- Generar certificado -->
        <div class="card shadow-sm mb-4 rounded-4">
            <div class="card-header bg-success text-white fw-bold">
                Generar Certificado
            </div>
            <div class="card-body">
                <form action="../CertificadoServlet" method="get">
                    <div class="mb-3">
                        <label for="codigo_barras" class="form-label">Código de barras</label>
                        <input type="text" id="codigo_barras" name="codigo_barras" class="form-control" required>
                    </div>
                    <button type="submit" class="btn btn-success">Generar Certificado</button>
                </form>
                <div class="mt-3">
                    
                    </a>
                </div>
            </div>
        </div>
    </div>
	
	</body>
</html>