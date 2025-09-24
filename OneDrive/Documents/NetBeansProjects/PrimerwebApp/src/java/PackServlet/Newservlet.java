package PackServlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "Newservlet", urlPatterns = {"/Newservlet"})
public class Newservlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        int numeroDeclarado = 15; // Simula la declaración de JSP

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Mi Primer Servlet</title>");
            out.println("</head>");
            out.println("<body style='font-family: Arial; text-align:center; margin-top:30px;'>");
            out.println("<h1>Mi primer Servlet</h1>");
            out.println("<h2>Carlos Mario Osorio Taborda</h2>");
            out.println("<p>¡Bienvenido a Jakarta EE 10!</p>");

            // --- Formas de insertar código JSP (Simulación en Servlet) ---
            out.println("<hr>");
            out.println("<h3>Formas de insertar código JSP</h3>");

            // Expresiones
            out.println("<h4>Expresiones</h4>");
            out.println("Carlos<br>");
            out.println("La suma de los números 10 + 10 es: " + (10 + 10) + "<br>");
            out.println("Si 10 es mayor que 5 es: " + (10 > 5) + "<br>");

            // Scriptlets (simulados con for en Java)
            out.println("<h4>Scriptlets</h4>");
            for (int i = 0; i <= 9; i++) {
                out.println("Tipo scriptle: " + i + "<br>");
            }

            // Declaraciones
            out.println("<h4>Declaraciones</h4>");
            out.println("El número declarado es: " + numeroDeclarado);

            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Mi primer Servlet en Jakarta EE 10";
    }
}
