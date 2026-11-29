/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javabiblioteca;

public class Estudiante extends Usuario {
    private String programaAcademico;

    public Estudiante(String idUsuario, String nombre, String apellido, String programaAcademico) {
        super(idUsuario, nombre, apellido);
        this.programaAcademico = programaAcademico;
    }

    public String getProgramaAcademico() { return programaAcademico; }

    @Override
    public int getLimitePrestamos() {
        return 3; // Límite estándar de 3 libros simultáneos
    }

    @Override
    public String obtenerPerfil() {
        return "[ESTUDIANTE] " + super.obtenerPerfil() + " | Programa: " + programaAcademico + 
               " | Cupo max.: " + getLimitePrestamos();
    }
}