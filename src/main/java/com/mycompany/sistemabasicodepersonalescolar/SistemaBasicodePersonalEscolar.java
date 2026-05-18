/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemabasicodepersonalescolar;

/**
 *
 * @author Elia
 */
public class SistemaBasicodePersonalEscolar {

    public static void main(String[] args) {

        
        Estudiante estudiante1 = new Estudiante(
                "Ana Lopez",
                20,
                "AALP030201",
                "Sistemas",
                4
        );

        
        Docente docente1 = new Docente(
                "Carlos Perez",
                40,
                "CAPE850101",
                "Programacion",
                12000
        );

        
        Administrativo admin1 = new Administrativo(
                "Laura Gomez",
                35,
                "LAGO890212",
                "Recursos Humanos",
                "Coordinadora"
        );

        
        estudiante1.mostrarDatosEstudiante();

        System.out.println();

        docente1.mostrarDatosDocente();

        System.out.println();

        admin1.mostrarDatosAdministrativo();
    }
}