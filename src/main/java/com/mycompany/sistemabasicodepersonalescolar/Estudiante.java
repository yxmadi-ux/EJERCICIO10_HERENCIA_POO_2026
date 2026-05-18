/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemabasicodepersonalescolar;

/**
 *
 * @author Elia
 */
public class Estudiante extends Persona {

    
    private String carrera;
    private int semestre;

    
    public Estudiante(String nombre, int edad, String curp,
                       String carrera, int semestre) {

        super(nombre, edad, curp);

        this.carrera = carrera;
        this.semestre = semestre;
    }

    
    public void mostrarDatosEstudiante() {

        System.out.println("=== ESTUDIANTE ===");

        mostrarDatos();

        System.out.println("Carrera: " + carrera);
        System.out.println("Semestre: " + semestre);
    }
}
