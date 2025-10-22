package Modelo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USUARIO
 */
/**
 * Tiene los datos que TODOS comparten: nombre, dirección, teléfono, fecha de nacimiento
 */
public class Persona {
    
    String nombre;
    String direccion;
    int telefono;
    double fechaNacimiento;
        
    public Persona(String nombre, String direccion, int telefono, double fechaNacimiento) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
    }
    
    // MÉTODO mostrarDatos()
    // Muestra la información de la persona
    // Las clases hijas van a CAMBIAR este método
    public void mostrarDatos() {
        System.out.println("========================================");
        System.out.println("       DATOS DE LA PERSONA");
        System.out.println("========================================");
        System.out.println("Nombre: " + nombre);
        System.out.println("Direccion: " + direccion);
        System.out.println("Telefono: " + telefono);
        System.out.println("Año de nacimiento: " + (int)fechaNacimiento);
        System.out.println("========================================");
    }
}


// EXPLICACIÓN DE ESTA CLASE:
// 1. Los ATRIBUTOS (nombre, direccion, etc.) son las características de la persona
// 2. El CONSTRUCTOR Persona(...) se usa cuando hacemos: new Persona(...)
// 3. El método mostrarDatos() imprime la información
// 4. Las clases Estudiantes y Profesores van a HEREDAR todo esto
