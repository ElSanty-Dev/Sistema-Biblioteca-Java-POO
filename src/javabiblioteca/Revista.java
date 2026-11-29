/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javabiblioteca;

public class Revista extends MaterialBibliografico {
    private int numeroEdicion;

    public Revista(String codigo, String titulo, String autor, int numeroEdicion) {
        super(codigo, titulo, autor);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() { return numeroEdicion; }

    @Override
    public int getDiasMaximosPrestamo() {
        return 5; // Las revistas tienen un plazo más corto de 5 días
    }

    @Override
    public String obtenerDetalle() {
        return "[REVISTA] " + super.obtenerDetalle() + " | Edicion No.: " + numeroEdicion;
    }
}