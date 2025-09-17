package servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/EliminarReservaServlet")


public class EliminarReservaServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idx = request.getParameter("index");
        try {
            int index = Integer.parseInt(idx);
            if (index >= 0 && index < ReservaServlet.listaReservas.size()) {
                ReservaServlet.listaReservas.remove(index);
            }
        } catch (NumberFormatException e) {
        }
        response.sendRedirect("ListaReservasServlet");
    }
}
