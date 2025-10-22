/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USUARIO
 */
public class Estudiantes extends Persona {
    
    int edad;

    // CONSTRUCTOR
    // Recibe los datos de Persona + la edad
    public Estudiantes(String nombre, String direccion, int telefono, 
                       double fechaNacimiento, int edad) {
        
        // SUPER llama al constructor de Persona (la clase padre)
        super(nombre, direccion, telefono, fechaNacimiento);
        
        // Guardamos la edad
        this.edad = edad;
    }
    
    

    // Verifica si el estudiante es menor de 18 años
    public boolean menorEdad() {
        if (edad < 18) {
            return true;  // SÍ es menor de edad
        } else {
            return false; // NO es menor de edad
        }
    }
    
    
    // Este método REEMPLAZA al de Persona
    // Ahora muestra TAMBIÉN la edad

    public void mostrarDatos() {
        System.out.println("========================================");
        System.out.println("      DATOS DEL ESTUDIANTE");
        System.out.println("========================================");
        System.out.println("Nombre: " + nombre);
        System.out.println("Direccion: " + direccion);
        System.out.println("Telefono: " + telefono);
        System.out.println("Año de nacimiento: " + (int)fechaNacimiento);
        System.out.println("Edad: " + edad + " años");
        
        if (menorEdad()) {
            System.out.println("Estado: MENOR DE EDAD");
        } else {
            System.out.println("Estado: MAYOR DE EDAD");
        }
        
        System.out.println("========================================");
    }
}


// EXPLICACIÓN DE ESTA CLASE:
// 1. "extends Persona" significa que HEREDA todo de Persona
// 2. super(...) llama al constructor del padre para inicializar los datos básicos
// 3. Agregamos el atributo "edad" que es específico de estudiantes
// 4. menorEdad() es un método NUEVO que solo tienen los estudiantes
// 5. mostrarDatos() es SOBREESCRITURA: reemplazamos el método del padre
