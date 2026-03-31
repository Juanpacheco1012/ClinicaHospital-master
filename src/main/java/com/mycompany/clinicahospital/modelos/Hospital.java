/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicahospital.modelos;

import java.util.ArrayList;

/**
 *
 * @author ESTUDIANTE
 */
public class Hospital {
    private String Nombre;
    private String Ciudad;
    private ArrayList<Consulta> Consultas;

    public Hospital() {
        Consultas = new ArrayList<>();
    }

    public Hospital(String Nombre, String Ciudad) {
        this.Nombre = Nombre;
        this.Ciudad = Ciudad;
        this.Consultas = new ArrayList<>();
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getCiudad() {
        return Ciudad;
    }

    public void setCiudad(String Ciudad) {
        this.Ciudad = Ciudad;
    }

    public ArrayList<Consulta> getConsultas() {
        return Consultas;
    }

    public void setConsultas(ArrayList<Consulta> Consultas) {
        this.Consultas = Consultas;
    }

        
    public void agregarConsulta(Consulta c) {
        Consultas.add(c);
    }

    
    @Override
    public String toString() {
        String Resultado = "Hospital: " + Nombre +
                           "\nCiudad: " + Ciudad +
                           "\n--- Consultas ---\n";

        for (Consulta c : Consultas) {
            Resultado += c.toString() + "\n";
        }
        return Resultado;
    }
}