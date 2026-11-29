/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javabiblioteca;

public class MaterialBibliografico {
    protected String codigo;
    protected String titulo;
    protected String autor;
    protected boolean disponible;

    public MaterialBibliografico(String codigo, String titulo, String autor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean esDisponible() { return disponible; }

    public void actualizarEstado(boolean disponible) {
        this.disponible = disponible;
    }

    // Método polimórfico que será sobrescrito en las subclases
    public int getDiasMaximosPrestamo() {
        return 8;
    }

    // Método polimórfico para mostrar detalles específicos
    public String obtenerDetalle() {
        return "Codigo: " + codigo + " | Titulo: " + titulo + " | Autor: " + autor + " | Disponible: " + disponible;
    }

    @Override
    public String toString() {
        return obtenerDetalle();
    }
}
