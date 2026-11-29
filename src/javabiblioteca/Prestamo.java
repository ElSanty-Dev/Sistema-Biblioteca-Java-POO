/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javabiblioteca;

import java.time.LocalDate;

public class Prestamo {
    private String idPrestamo;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionEstimada;
    private LocalDate fechaDevolucionReal;
    private boolean activo;
    private Usuario usuario;
    private MaterialBibliografico material;

    public Prestamo(String idPrestamo, Usuario usuario, MaterialBibliografico material, int diasPrestamo) {
        this.idPrestamo = idPrestamo;
        this.usuario = usuario;
        this.material = material;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucionEstimada = this.fechaPrestamo.plusDays(diasPrestamo);
        this.fechaDevolucionReal = null;
        this.activo = true;
    }

    public String getIdPrestamo() { return idPrestamo; }
    public boolean isActivo() { return activo; }
    public Usuario getUsuario() { return usuario; }
    public MaterialBibliografico getMaterial() { return material; }

    public void registrarDevolucion() {
        this.activo = false;
        this.fechaDevolucionReal = LocalDate.now();
        this.material.actualizarEstado(true);
    }

    @Override
    public String toString() {
        return "Prestamo [ID=" + idPrestamo + ", Usuario=" + usuario.getNombre() + " " + usuario.getApellido() +
               ", Material='" + material.getTitulo() + "', Vence=" + fechaDevolucionEstimada + ", Activo=" + activo + "]";
    }
}