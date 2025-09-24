<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Inicio de Sesión</title>
    <!-- Aquí enlazamos el CSS desde la carpeta css -->
    <link rel="stylesheet" type="text/css" href="css/order.css">
</head>
<body>
    <h2>Iniciar Sesión</h2>
    <form action="Newservlet" method="post">
        <label>Email:</label>
        <input type="text" name="email"><br><br>

        <label>Contraseña:</label>
        <input type="password" name="password"><br><br>

        <input type="submit" value="Ingresar">
    </form>
</body>
</html>
