<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>LegalAgenCit - Agendar Cita</title>
    </head>
    <body>
        <h1>Agendar Nueva Cita Legal</h1>
        <!-- El método POST envía los datos de forma segura al Servlet -->
        <form action="CitaServlet" method="POST">
            ID Cliente: <input type="number" name="txtCliente" required><br><br>
            ID Abogado: <input type="number" name="txtAbogado" required><br><br>
            Fecha: <input type="date" name="txtFecha" required><br><br>
            Hora: <input type="time" name="txtHora" required><br><br>
            Motivo: <textarea name="txtMotivo"></textarea><br><br>
            
            <input type="submit" value="Agendar Cita">
        </form>
        
        <br>
        <a href="CitaServlet?accion=listar">Ver todas las citas (Método GET)</a>
    </body>
</html>