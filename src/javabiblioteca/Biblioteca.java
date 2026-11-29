/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javabiblioteca;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private String nit;
    private List<MaterialBibliografico> catalogo;
    private List<Usuario> usuariosRegistrados;
    private List<Prestamo> registroPrestamos;
    private int contadorPrestamos;

    public Biblioteca(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
        this.catalogo = new ArrayList<>();
        this.usuariosRegistrados = new ArrayList<>();
        this.registroPrestamos = new ArrayList<>();
        this.contadorPrestamos = 1;
    }

    // Método polimórfico: acepta cualquier subclase de MaterialBibliografico (Libro o Revista)
    public void registrarMaterial(MaterialBibliografico material) {
        catalogo.add(material);
        System.out.println("Material registrado -> " + material.obtenerDetalle());
    }

    // Método polimórfico: acepta Estudiante o Docente
    public void registrarUsuario(Usuario usuario) {
        usuariosRegistrados.add(usuario);
        System.out.println("Usuario registrado -> " + usuario.obtenerPerfil());
    }

    // SOBRECARGA 1: Búsqueda por título
    public List<MaterialBibliografico> buscarMaterial(String titulo) {
        List<MaterialBibliografico> resultados = new ArrayList<>();
        for (MaterialBibliografico item : catalogo) {
            if (item.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultados.add(item);
            }
        }
        return resultados;
    }

    // SOBRECARGA 2: Búsqueda especificando criterio ("titulo" o "autor")
    public List<MaterialBibliografico> buscarMaterial(String texto, String criterio) {
        List<MaterialBibliografico> resultados = new ArrayList<>();
        for (MaterialBibliografico item : catalogo) {
            if (criterio.equalsIgnoreCase("autor") && item.getAutor().toLowerCase().contains(texto.toLowerCase())) {
                resultados.add(item);
            } else if (criterio.equalsIgnoreCase("titulo") && item.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                resultados.add(item);
            }
        }
        return resultados;
    }

    public int contarPrestamosActivos(String idUsuario) {
        int contador = 0;
        for (Prestamo p : registroPrestamos) {
            if (p.getUsuario().getIdUsuario().equals(idUsuario) && p.isActivo()) {
                contador++;
            }
        }
        return contador;
    }

    // SOBRECARGA 1: Préstamo con días automáticos según el tipo de material (polimorfismo)
    public boolean realizarPrestamo(String idUsuario, String codigoMaterial) {
        MaterialBibliografico material = buscarPorCodigo(codigoMaterial);
        if (material == null) {
            System.out.println("[ERROR] Material con codigo " + codigoMaterial + " no encontrado.");
            return false;
        }
        return realizarPrestamo(idUsuario, codigoMaterial, material.getDiasMaximosPrestamo());
    }

    // SOBRECARGA 2: Préstamo especificando una cantidad de días personalizada
    public boolean realizarPrestamo(String idUsuario, String codigoMaterial, int diasPrestamo) {
        Usuario usuarioEncontrado = buscarUsuarioPorId(idUsuario);
        if (usuarioEncontrado == null) {
            System.out.println("[ERROR] Usuario con ID " + idUsuario + " no registrado.");
            return false;
        }

        // Polimorfismo en tiempo de ejecución: evalúa 3 para Estudiante o 5 para Docente
        int limite = usuarioEncontrado.getLimitePrestamos();
        if (contarPrestamosActivos(idUsuario) >= limite) {
            System.out.println("[RECHAZADO] " + usuarioEncontrado.getNombre() + 
                               " alcanzo su limite maximo de " + limite + " prestamos activos.");
            return false;
        }

        MaterialBibliografico materialEncontrado = buscarPorCodigo(codigoMaterial);
        if (materialEncontrado == null || !materialEncontrado.esDisponible()) {
            System.out.println("[RECHAZADO] El material '" + codigoMaterial + "' no esta disponible.");
            return false;
        }

        String idPrestamo = "PRES-" + contadorPrestamos++;
        Prestamo nuevoPrestamo = new Prestamo(idPrestamo, usuarioEncontrado, materialEncontrado, diasPrestamo);
        materialEncontrado.actualizarEstado(false);
        registroPrestamos.add(nuevoPrestamo);

        System.out.println("[EXITO] " + nuevoPrestamo);
        return true;
    }

    public boolean realizarDevolucion(String idPrestamo) {
        for (Prestamo p : registroPrestamos) {
            if (p.getIdPrestamo().equals(idPrestamo) && p.isActivo()) {
                p.registrarDevolucion();
                System.out.println("[EXITO] Devolucion completada para " + idPrestamo + 
                                   ". Material '" + p.getMaterial().getTitulo() + "' disponible nuevamente.");
                return true;
            }
        }
        System.out.println("[ERROR] Prestamo activo no encontrado: " + idPrestamo);
        return false;
    }

    private MaterialBibliografico buscarPorCodigo(String codigo) {
        for (MaterialBibliografico m : catalogo) {
            if (m.getCodigo().equalsIgnoreCase(codigo)) return m;
        }
        return null;
    }

    private Usuario buscarUsuarioPorId(String id) {
        for (Usuario u : usuariosRegistrados) {
            if (u.getIdUsuario().equalsIgnoreCase(id)) return u;
        }
        return null;
    }
}