/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicahospital.modelos;

/**
 *
 * @author ESTUDIANTE
 */
public class Medico extends Persona {
    private String Especialidad;
    private String TarjetaProfesional;

    public Medico() {}

    public Medico(String nombre, int edad, String cedula, String telefono,
              String especialidad, int consultorio) {
    super(nombre, edad, cedula, telefono);
    this.Especialidad = especialidad;
    this.TarjetaProfesional = "TP-" + cedula;
}

    public String getEspecialidad() {
        return Especialidad;
    }

    public void setEspecialidad(String Especialidad) {
        this.Especialidad = Especialidad;
    }

    public String getTarjetaProfesional() {
        return TarjetaProfesional;
    }

    public void setTarjetaProfesional(String TarjetaProfesional) {
        this.TarjetaProfesional = TarjetaProfesional;
    }

    public void presentarse() {
    System.out.println("Hola, soy el medico " + nombre + " especialista en " + Especialidad);
    }

    @Override
    public String toString() {
        return super.toString() +
               " - Especialidad: " + Especialidad +
               " - TarjetaProfesional: " + TarjetaProfesional;
    }
}