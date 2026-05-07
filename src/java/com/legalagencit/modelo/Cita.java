package com.legalagencit.modelo;

import java.sql.Date;
import java.sql.Time;

public class Cita {
    private int idCita;
    private int idCliente;
    private int idAbogado;
    private Date fechaCita;
    private Time horaCita;
    private String estadoCita;
    private String motivoCita;

    // Constructor vacío
    public Cita() {}

    // Getters y Setters
    public int getIdCita() { return idCita; }
    public void setIdCita(int idCita) { this.idCita = idCita; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdAbogado() { return idAbogado; }
    public void setIdAbogado(int idAbogado) { this.idAbogado = idAbogado; }

    public Date getFechaCita() { return fechaCita; }
    public void setFechaCita(Date fechaCita) { this.fechaCita = fechaCita; }

    public Time getHoraCita() { return horaCita; }
    public void setHoraCita(Time horaCita) { this.horaCita = horaCita; }

    public String getEstadoCita() { return estadoCita; }
    public void setEstadoCita(String estadoCita) { this.estadoCita = estadoCita; }

    public String getMotivoCita() { return motivoCita; }
    public void setMotivoCita(String motivoCita) { this.motivoCita = motivoCita; }
}