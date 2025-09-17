<%-- 
    Document   : reservas
    Created on : 12/09/2025, 11:20:18 a. m.
    Author     : carlo
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, servlets.ReservaServlet.Reserva" %>
<html>
<head>
<title>Lista de Reservas</title>
</head>
<body>
<h2>Reservas Realizadas</h2>

<%
    List<Reserva> reservas = (List<Reserva>) request.getAttribute("reservas");
    if (reservas == null || reservas.isEmpty()) {
%>
    <p>No hay reservas registradas.</p>
<%
    } else {
%>
    <table border="1" cellpadding="5">
        <tr>
            <th>Nombre</th>
            <th>Fecha</th>
            <th>Espacio</th>
            <th>Duración (horas)</th>
            <th>Acción</th>
        </tr>
        <%
            for (int i=0; i<reservas.size(); i++) {
                Reserva r = reservas.get(i);
        %>
        <tr>
            <td><%= r.getNombre() %></td>
            <td><%= r.getFecha() %></td>
            <td><%= r.getEspacio() %></td>
            <td><%= r.getDuracion() %></td>
            <td>
                <form action="EliminarReservaServlet" method="post">
                    <input type="hidden" name="index" value="<%= i %>">
                    <input type="submit" value="Eliminar">
                </form>
            </td>
        </tr>
        <%
            }
        %>
    </table>
<%
    }
%>
<p><a href="index.html">Volver a la página principal</a></p>
</body>
</html>
