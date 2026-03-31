/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.clinicahospital;

import com.mycompany.clinicahospital.modelos.Consulta;
import com.mycompany.clinicahospital.modelos.Hospital;
import com.mycompany.clinicahospital.modelos.Medico;

/**
 *
 * @author ESTUDIANTE
 */
public class ClinicaHospital {

    public static void main(String[] args) {

       
        
        Hospital h = new Hospital("Clínica Santa María", "Bogotá");

        Consulta c1 = new Consulta("10/03/2026", "Dolor cabeza", "Migraña", 30);
        Consulta c2 = new Consulta("11/03/2026", "Fiebre", "Gripe", 20);
        Consulta c3 = new Consulta("12/03/2026", "Dolor estómago", "Gastritis", 25);

        h.agregarConsulta(c1);
        h.agregarConsulta(c2);
        h.agregarConsulta(c3);

     
        Medico m1 = new Medico("Juan", 45, "123", "3001111111", "Cardiología", 101);
        Medico m2 = new Medico("Ana", 38, "456", "3002222222", "Medicina General", 102);
        m1.presentarse();
        m2.presentarse();
     
        System.out.println("\n--- MÉDICOS ---");
        System.out.println(m1);
        System.out.println(m2);

        System.out.println("\n--- HOSPITAL ---");
        System.out.println(h);
    }
}