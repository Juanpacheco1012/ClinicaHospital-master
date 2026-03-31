/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicahospital.modelos;

/**
 *
 * @author ESTUDIANTE
 */
public class Consulta {
   private String Fecha;
   private String Motivo;
   private String Diagnostico;
   private int duracion;

    public Consulta() {
    }

    public Consulta(String Fecha, String Motivo, String Diagnostico, int duracion) {
        this.Fecha = Fecha;
        this.Motivo = Motivo;
        this.Diagnostico = Diagnostico;
        this.duracion =duracion;
    }

  

    public String getFecha() {
        return Fecha;
    }

    public void setFecha(String Fecha) {
        this.Fecha = Fecha;
    }

    public String getMotivo() {
        return Motivo;
    }

    public void setMotivo(String Motivo) {
        this.Motivo = Motivo;
    }

    public String getDiagnostico() {
        return Diagnostico;
    }

    public void setDiagnostico(String Diagnostico) {
        this.Diagnostico = Diagnostico;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    
   
   @Override
   public String toString()
   {
   return "Consulta -> " + "Fecha: " + Fecha +", Motivo: " + Motivo + ", Diagnostico: " + Diagnostico + ", Duracion: " + duracion;
   }
}

