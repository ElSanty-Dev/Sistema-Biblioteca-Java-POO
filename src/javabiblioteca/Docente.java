/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javabiblioteca;

public class Docente extends Usuario {
    private String facultad;

    public Docente(String idUsuario, String nombre, String apellido, String facultad) {
        super(idUsuario, nombre, apellido);
        this.facultad = facultad;
    }

    public String getFacultad() { return facultad; }

    @Override
    public int getLimitePrestamos() {
        return 5; // Beneficio polimórfico: hasta 5 préstamos simultáneos
    }

    @Override
    public String obtenerPerfil() {
        return "[DOCENTE] " + super.obtenerPerfil() + " | Facultad: " + facultad + 
               " | Cupo max.: " + getLimitePrestamos();
    }
}