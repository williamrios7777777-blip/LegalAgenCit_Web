package com.legalagencit.controlador;

import com.legalagencit.modelo.Cita;
import com.legalagencit.persistencia.CitaDAO;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "CitaServlet", urlPatterns = {"/CitaServlet"})
public class CitaServlet extends HttpServlet {

    CitaDAO dao = new CitaDAO();

    // Método GET: Se usa para CONSULTAR (Listar)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion != null && accion.equals("listar")) {
            request.setAttribute("lista", dao.consultarCitas());
            request.getRequestDispatcher("listaCitas.jsp").forward(request, response);
        }
    }

    // Método POST: Se usa para INSERTAR (Guardar formulario)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Recibimos los datos del formulario
        int idCli = Integer.parseInt(request.getParameter("txtCliente"));
        int idAbo = Integer.parseInt(request.getParameter("txtAbogado"));
        String fecha = request.getParameter("txtFecha");
        String hora = request.getParameter("txtHora");
        String motivo = request.getParameter("txtMotivo");

        // Creamos el objeto Cita
        Cita nuevaCita = new Cita();
        nuevaCita.setIdCliente(idCli);
        nuevaCita.setIdAbogado(idAbo);
        nuevaCita.setFechaCita(Date.valueOf(fecha));
        nuevaCita.setHoraCita(Time.valueOf(hora + ":00"));
        nuevaCita.setEstadoCita("Pendiente");
        nuevaCita.setMotivoCita(motivo);

        // Guardamos en la BD usando el DAO que ya tenías
        dao.insertarCita(nuevaCita);

        // Enviamos un mensaje de éxito a la página
        response.getWriter().println("<h1>Cita registrada con éxito en LegalAgenCit</h1>");
        response.getWriter().println("<a href='registroCita.jsp'>Volver</a>");
    }
}
