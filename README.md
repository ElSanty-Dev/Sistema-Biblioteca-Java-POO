<div align="center">

# 📚 Sistema de Gestión de Biblioteca (Java POO)

**Proyecto Integrador – Programación I: Orientada a Objetos Básica**  
*Institución Universitaria Digital de Antioquia (IU Digital)*

![Java](https://img.shields.io/badge/Java-21.0.10_LTS-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![NetBeans](https://img.shields.io/badge/Apache_NetBeans-IDE_25-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white)
![Paradigma](https://img.shields.io/badge/Paradigma-POO-2EA44F?style=for-the-badge)
![Estado](https://img.shields.io/badge/Estado-Completado-success?style=for-the-badge)

</div>

---

## 📖 Descripción del Proyecto

Aplicación de consola desarrollada en **Java 21 (LTS)** mediante **Apache NetBeans IDE 25** que automatiza el control de inventario bibliográfico, el registro de usuarios y la gestión transaccional de préstamos y devoluciones de una biblioteca.

El sistema implementa componentes modulares y reutilizables bajo los pilares de la **Programación Orientada a Objetos (POO)**: abstracción, encapsulamiento, herencia y polimorfismo.

---

## 🏗️ Arquitectura y Pilares de POO Aplicados

| Pilar POO | Implementación en el Sistema |
| :--- | :--- |
| **🔒 Encapsulamiento** | Protección de atributos mediante visibilidad `private` y `protected`, restringiendo la modificación directa del estado de los objetos y exponiendo operaciones validadas con métodos `public`. |
| **🧬 Herencia** | • **`MaterialBibliografico`** (Superclase) ➡️ `Libro` y `Revista` (Subclases).<br>• **`Usuario`** (Superclase) ➡️ `Estudiante` y `Docente` (Subclases). |
| **🎭 Polimorfismo (`@Override`)** | • **Cupos diferenciados:** `Estudiante` tiene un límite de **3 préstamos** simultáneos; `Docente` cuenta con un cupo ampliado de **5 préstamos**.<br>• **Plazos por material:** `Libro` se presta por **15 días** y `Revista` por **5 días**. |
| **⚡ Sobrecarga (`Overloading`)** | • `buscarMaterial(titulo)` y `buscarMaterial(texto, criterio)`.<br>• `realizarPrestamo(idUsuario, codigo)` y `realizarPrestamo(idUsuario, codigo, dias)`. |

---

## 📂 Estructura del Repositorio

```text
Sistema-Biblioteca-Java-POO/
├── Diagramas/
│   └── Diagrama_Clases_UML.png                     # Diagrama de clases UML actualizado
├── Docs/
│   └── EA4_ProyectoIntegrador_SantiagoMontoya.pdf  # Documentación técnica (Normas APA)
├── src/
│   └── javabiblioteca/
│       ├── MaterialBibliografico.java              # Superclase base de publicaciones
│       ├── Libro.java                              # Subclase Libro (plazo: 15 días)
│       ├── Revista.java                            # Subclase Revista (plazo: 5 días)
│       ├── Usuario.java                            # Superclase base de usuarios
│       ├── Estudiante.java                         # Subclase Estudiante (límite: 3 préstamos)
│       ├── Docente.java                            # Subclase Docente (límite: 5 préstamos)
│       ├── Prestamo.java                           # Entidad transaccional de préstamos
│       ├── Biblioteca.java                         # Controlador principal y reglas de negocio
│       └── JavaBiblioteca.java                     # Clase ejecutable (método main)
└── README.md
```

---

## ⚙️ Requisitos del Sistema

* **Java Development Kit (JDK):** Versión 17 o superior *(desarrollado y probado en **Java 21.0.10 LTS**)*.
* **IDE recomendado:** Apache NetBeans IDE 25 *(compatible con IntelliJ IDEA o Eclipse)*.

---

## 🚀 Instrucciones de Ejecución

### Opción A: Ejecución desde Apache NetBeans IDE

1. Clona este repositorio en tu equipo:
   ```bash
   git clone https://github.com/ElSanty-Dev/Sistema-Biblioteca-Java-POO.git
   ```
2. Abre **Apache NetBeans IDE 25**.
3. Crea un nuevo proyecto (**File > New Project... > Java Application**) o abre la carpeta del proyecto asegurando que el paquete `javabiblioteca` (con los 9 archivos `.java`) se encuentre dentro de `src`.
4. Haz clic derecho sobre **`JavaBiblioteca.java`** y selecciona **Run File** (`Shift + F6`).

### Opción B: Ejecución desde Terminal / Consola

1. Ubícate dentro de la carpeta `src` del proyecto:
   ```bash
   cd Sistema-Biblioteca-Java-POO/src
   ```
2. Compila todas las clases del paquete:
   ```bash
   javac javabiblioteca/*.java
   ```
3. Ejecuta la clase principal:
   ```bash
   java javabiblioteca.JavaBiblioteca
   ```

---

## 👨‍💻 Autor

<div align="center">
  <a href="[https://github.com/ElSanty-Dev](https://github.com/ElSanty-Dev)">
    <img src="[https://github.com/ElSanty-Dev.png](https://github.com/ElSanty-Dev.png)" width="100" height="100" style="border-radius: 50%;" alt="Santiago de Jesús Montoya Vélez"/>
  </a>

  ### **Santiago de Jesús Montoya Vélez**
  *Estudiante de Tecnología en Desarrollo de Software*  
  **Institución Universitaria Digital de Antioquia (IU Digital)** – 2026

  [![GitHub](https://img.shields.io/badge/GitHub-@ElSanty--Dev-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/ElSanty-Dev)
</div>
