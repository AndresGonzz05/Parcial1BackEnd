package servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ReservaServlet")

public class ReservaServlet extends HttpServlet {


    public static List<Reserva> listaReservas = new ArrayList<Reserva>();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre = request.getParameter("nombre");
        String fecha = request.getParameter("fecha");
        String espacio = request.getParameter("espacio");
        String duracion = request.getParameter("duracion");

        if (nombre == null || nombre.trim().isEmpty() ||
            fecha == null || fecha.trim().isEmpty() ||
            espacio == null || espacio.trim().isEmpty() ||
            duracion == null || duracion.trim().isEmpty()) {
            response.sendRedirect("index.html?error=Todos los campos son obligatorios");
            return;
        }

        try {
            int horas = Integer.parseInt(duracion);
            if (horas <= 0) throw new NumberFormatException();


            Reserva nueva = new Reserva(nombre, fecha, espacio, horas);
            listaReservas.add(nueva);

            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println("<html><body>");
            response.getWriter().println("<h2>Reserva Confirmada</h2>");
            response.getWriter().println("<p>Nombre: " + nombre + "</p>");
            response.getWriter().println("<p>Fecha: " + fecha + "</p>");
            response.getWriter().println("<p>Espacio: " + espacio + "</p>");
            response.getWriter().println("<p>Duración: " + horas + " horas</p>");
            response.getWriter().println("<p><a href='ListaReservasServlet'>Ver todas las reservas</a></p>");
            response.getWriter().println("<p><a href='index.html'>Volver</a></p>");
            response.getWriter().println("</body></html>");

        } catch (NumberFormatException e) {
            response.sendRedirect("index.html?error=Duración inválida");
        }
    }

    public static class Reserva {
        private String nombre;
        private String fecha;
        private String espacio;
        private int duracion;

        public Reserva(String nombre, String fecha, String espacio, int duracion) {
            this.nombre = nombre;
            this.fecha = fecha;
            this.espacio = espacio;
            this.duracion = duracion;
        }
        public String getNombre() { return nombre; }
        public String getFecha() { return fecha; }
        public String getEspacio() { return espacio; }
        public int getDuracion() { return duracion; }
    }
}
