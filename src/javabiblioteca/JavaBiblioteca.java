/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javabiblioteca;

import java.util.List;

public class JavaBiblioteca {
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("  SISTEMA DE BIBLIOTECA - HERENCIA Y POLIMORFISMO (EA3)   ");
        System.out.println("==========================================================\n");

        Biblioteca biblioteca = new Biblioteca("Biblioteca IU Digital", "900123456-1");

        // 1. Registro polimórfico de materiales (Libros y Revistas)
        System.out.println("--- 1. REGISTRO DE MATERIAL BIBLIOGRAFICO ---");
        MaterialBibliografico l1 = new Libro("LIB-01", "Cien Anos de Soledad", "Gabriel Garcia Marquez", "Novela");
        MaterialBibliografico l2 = new Libro("LIB-02", "El Principito", "Antoine de Saint-Exupery", "Fabula");
        MaterialBibliografico l3 = new Libro("LIB-03", "Don Quijote", "Miguel de Cervantes", "Clasico");
        MaterialBibliografico r1 = new Revista("REV-01", "National Geographic", "Varios Autores", 245);
        MaterialBibliografico r2 = new Revista("REV-02", "Revista Ingenieria Hoy", "IU Digital", 12);

        biblioteca.registrarMaterial(l1);
        biblioteca.registrarMaterial(l2);
        biblioteca.registrarMaterial(l3);
        biblioteca.registrarMaterial(r1);
        biblioteca.registrarMaterial(r2);

        // 2. Registro polimórfico de usuarios (Estudiantes y Docentes)
        System.out.println("\n--- 2. REGISTRO DE USUARIOS ---");
        Usuario estudiante = new Estudiante("1001", "Santiago", "Montoya", "Tecnologia en Desarrollo de Software");
        Usuario docente = new Docente("1002", "Carolina", "Marquez", "Facultad de Ingenieria");

        biblioteca.registrarUsuario(estudiante);
        biblioteca.registrarUsuario(docente);

        // 3. Prueba de Sobrecarga de Métodos en Búsqueda
        System.out.println("\n--- 3. PRUEBA DE SOBRECARGA EN BUSQUEDA ---");
        List<MaterialBibliografico> busqTitulo = biblioteca.buscarMaterial("Principito");
        System.out.println("Busqueda por titulo ('Principito'): " + busqTitulo);

        List<MaterialBibliografico> busqAutor = biblioteca.buscarMaterial("IU Digital", "autor");
        System.out.println("Busqueda por autor ('IU Digital'): " + busqAutor);

        // 4. Prueba de Polimorfismo en Préstamos (Límites y días distintos)
        System.out.println("\n--- 4. PRUEBA DE POLIMORFISMO EN PRESTAMOS ---");
        // Estudiante Santiago (límite máximo: 3 préstamos)
        biblioteca.realizarPrestamo("1001", "LIB-01"); // 15 días por ser Libro
        biblioteca.realizarPrestamo("1001", "REV-01"); // 5 días por ser Revista
        biblioteca.realizarPrestamo("1001", "LIB-02", 20); // Sobrecarga: 20 días personalizados
        // Intento de 4to préstamo para Estudiante (Debe ser rechazado)
        biblioteca.realizarPrestamo("1001", "LIB-03");

        System.out.println();
        // Docente Carolina (límite máximo polimórfico: 5 préstamos)
        biblioteca.realizarPrestamo("1002", "LIB-03");
        biblioteca.realizarPrestamo("1002", "REV-02");

        // 5. Devolución y liberación de cupo
        System.out.println("\n--- 5. DEVOLUCION Y LIBERACION DE CUPO ---");
        biblioteca.realizarDevolucion("PRES-1");
        biblioteca.realizarPrestamo("1001", "REV-02"); // Ya se devolvió o se intenta otro disponible
    }
}