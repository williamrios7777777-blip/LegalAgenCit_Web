<%@page import="java.util.List"%>
<%@page import="com.legalagencit.modelo.Cita"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>LegalAgenCit - Listado de Citas</title>
        <style>
            table { width: 80%; border-collapse: collapse; }
            th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }
            th { background-color: #f2f2f2; }
        </style>
    </head>
    <body>
        <h1>Citas Programadas (Consulta vía GET)</h1>
        
        <table>
            <tr>
                <th>ID</th>
                <th>Cliente ID</th>
                <th>Estado</th>
                <th>Fecha</th>
            </tr>
            <%
                // Recuperamos la lista que el Servlet envió
                List<Cita> lista = (List<Cita>) request.getAttribute("lista");
                if (lista != null) {
                    for (Cita c : lista) {
            %>
            <tr>
                <td><%= c.getIdCita() %></td>
                <td><%= c.getIdCliente() %></td>
                <td><%= c.getEstadoCita() %></td>
                <td><%= c.getFechaCita() %></td>
            </tr>
            <% 
                    }
                } else {
            %>
            <tr><td colspan="4">No hay citas para mostrar.</td></tr>
            <% } %>
        </table>
        
        <br>
        <a href="registroCita.jsp">Agendar otra cita</a>
    </body>
</html>