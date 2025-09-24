<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    HttpSession sesion = request.getSession(false);
    String usuario = (sesion != null) ? (String) sesion.getAttribute("usuario") : null;

    if (usuario == null) {
        response.sendRedirect("index.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Bienvenido</title>
    <link rel="stylesheet" type="text/css" href="css/styles.css">
</head>
<body>
    <h2>Bienvenido, <%= usuario %> 👋</h2>

    <h3>Contenido después de iniciar sesión</h3>

    <!-- Expresiones JSP -->
    <h4>Expresiones</h4>
    Carlos <br>
    La suma de los números 10 + 10 es: <%= 10 + 10 %> <br>
    Si 10 es mayor que 5 es: <%= 10 > 5 %> <br>

    <!-- Scriptlets -->
    <h4>Scriptlets</h4>
    <%
        for (int i = 0; i <= 9; i++) {
            out.println("Tipo scriptlet: " + i + "<br>");
        }
    %>

    <!-- Declaraciones -->
    <h4>Declaraciones</h4>
    <%! int numero = 15; %>
    El número declarado es: <%= numero %>

    <br><br>
    <form action="CerrarSesion" method="post">
        <input type="submit" value="Cerrar Sesión">
    </form>
</body>
</html>
