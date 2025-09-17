package servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ListaReservasServlet")

public class ListaReservasServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("reservas", ReservaServlet.listaReservas);
        RequestDispatcher rd = request.getRequestDispatcher("reservas.jsp");
        rd.forward(request, response);
    }
}
