/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USUARIO
 */
public class Profesores extends Persona {
    
    int cedula;
    String areaTrabajo;
    int horasPorMes;
    int salarioPorHora;
    
    public Profesores(String nombre, String direccion, int telefono, 
                      double fechaNacimiento, int cedula, String areaTrabajo, 
                      int horasPorMes, int salarioPorHora) {
        
        // SUPER llama al constructor de Persona (la clase padre)
        super(nombre, direccion, telefono, fechaNacimiento);
        
        // Guardamos los datos del profesor
        this.cedula = cedula;
        this.areaTrabajo = areaTrabajo;
        this.horasPorMes = horasPorMes;
        this.salarioPorHora = salarioPorHora;
    }
    
    // MÉTODO preparacionDeClase()
    // Siempre devuelve true (todos reciben preparación)

    public boolean preparacionDeClase() {
        return true;
    }
    
    

    // MÉTODO pagoMensual()
    // Calcula el pago total del profesor en el mes
    // FÓRMULA: (salarioPorHora × horasPorMes) + 20% de preparación

    public double pagoMensual() {
        // Paso 1: Calcular el salario base
        double salarioBase = salarioPorHora * horasPorMes;
        
        // Paso 2: Calcular el 20% de preparación
        double preparacion = salarioBase * 0.20;
        
        // Paso 3: Sumar todo
        double pagoTotal = salarioBase + preparacion;
        
        return pagoTotal;
    }
    
    

    // MÉTODO prestacionesSociales()
    // Calcula las prestaciones (17% del pago mensual)

    public double prestacionesSociales() {
        double pago = pagoMensual();
        double prestaciones = pago * 0.17;
        return prestaciones;
    }
    
    

    // MÉTODO mostrarDatos() - SOBREESCRITURA
    // Este método REEMPLAZA al de Persona
    // Muestra TODA la información del profesor

    public void mostrarDatos() {
        System.out.println("========================================");
        System.out.println("       DATOS DEL PROFESOR");
        System.out.println("========================================");
        System.out.println("Nombre: " + nombre);
        System.out.println("Cedula: " + cedula);
        System.out.println("Direccion: " + direccion);
        System.out.println("Telefono: " + telefono);
        System.out.println("Año de nacimiento: " + (int)fechaNacimiento);
        System.out.println("Area de trabajo: " + areaTrabajo);
        System.out.println("");
        System.out.println("--- INFORMACION SALARIAL ---");
        System.out.println("Horas trabajadas en el mes: " + horasPorMes);
        System.out.println("Salario por hora: $" + salarioPorHora);
        
        // Calcular y mostrar los valores
        double salarioBase = salarioPorHora * horasPorMes;
        double preparacion = salarioBase * 0.20;
        
        System.out.println("Salario base: $" + salarioBase);
        System.out.println("Preparacion de clase (20%): $" + preparacion);
        System.out.println("PAGO MENSUAL TOTAL: $" + pagoMensual());
        System.out.println("Prestaciones sociales (17%): $" + prestacionesSociales());
        System.out.println("========================================");
    }
}


// EXPLICACIÓN DE ESTA CLASE:
// 1. "extends Persona" significa que HEREDA todo de Persona
// 2. super(...) llama al constructor del padre
// 3. Agregamos 4 atributos nuevos: cedula, areaTrabajo, horasPorMes, salarioPorHora
// 4. preparacionDeClase() siempre devuelve true
// 5. pagoMensual() hace el cálculo del salario total
// 6. prestacionesSociales() calcula el 17% del pago mensual
// 7. mostrarDatos() es SOBREESCRITURA: muestra info completa del profesor
