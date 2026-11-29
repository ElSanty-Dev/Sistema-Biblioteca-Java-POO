/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javabiblioteca;

public class Libro extends MaterialBibliografico {
    private String genero;

    public Libro(String codigo, String titulo, String autor, String genero) {
        super(codigo, titulo, autor);
        this.genero = genero;
    }

    public String getGenero() { return genero; }

    @Override
    public int getDiasMaximosPrestamo() {
        return 15; // Los libros se prestan por 15 días
    }

    @Override
    public String obtenerDetalle() {
        return "[LIBRO] " + super.obtenerDetalle() + " | Genero: " + genero;
    }
}