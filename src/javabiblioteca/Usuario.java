/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javabiblioteca;

public class Usuario {
    protected String idUsuario;
    protected String nombre;
    protected String apellido;

    public Usuario(String idUsuario, String nombre, String apellido) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getIdUsuario() { return idUsuario; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }

    // Método polimórfico: regla base de 3 préstamos
    public int getLimitePrestamos() {
        return 3;
    }

    public String obtenerPerfil() {
        return "ID: " + idUsuario + " | Nombre: " + nombre + " " + apellido;
    }

    @Override
    public String toString() {
        return obtenerPerfil();
    }
}