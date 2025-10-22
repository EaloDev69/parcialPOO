/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.parcialpoo;

import Modelo.Estudiantes;
import Modelo.Profesores;
import java.util.ArrayList;

/**
 *
 * @author USUARIO
 */
public class Main {
    static ArrayList<Estudiantes> listaEstudiantes = new ArrayList<>();
    static ArrayList<Profesores> listaProfesores = new ArrayList<>();
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   SISTEMA DE GESTION DEL COLEGIO");
        System.out.println("========================================\n");
        
        // Crear datos de ejemplo
        crearDatos();
        
        // REPORTE 1: Todos los estudiantes
        System.out.println("\n========================================");
        System.out.println("REPORTE 1: LISTA DE ESTUDIANTES");
        System.out.println("========================================\n");
        reporteEstudiantes(listaEstudiantes);
        
        // REPORTE 2: Solo menores de edad (SOBRECARGA)
        System.out.println("\n========================================");
        System.out.println("REPORTE 2: ESTUDIANTES MENORES DE EDAD");
        System.out.println("========================================\n");
        reporteEstudiantes(listaEstudiantes, true);
        
        // REPORTE 3: Profesores ordenados por salario
        System.out.println("\n========================================");
        System.out.println("REPORTE 3: PROFESORES POR SALARIO");
        System.out.println("========================================\n");
        reporteProfesores(listaProfesores);
    }
    
    
    // MÉTODO crearDatos()
    // Crea estudiantes y profesores de ejemplo

    public static void crearDatos() {
        // Crear 5 estudiantes
        Estudiantes est1 = new Estudiantes("Carlos Perez", "Calle 5", 3001234, 2008, 16);
        Estudiantes est2 = new Estudiantes("Maria Lopez", "Carrera 15", 3009876, 2006, 18);
        Estudiantes est3 = new Estudiantes("Juan Ramirez", "Avenida 6", 3005551, 2007, 17);
        Estudiantes est4 = new Estudiantes("Ana Martinez", "Calle 20", 3004445, 2005, 19);
        Estudiantes est5 = new Estudiantes("Diego Torres", "Carrera 8", 3002223, 2009, 15);
        
        // Agregar a la lista
        listaEstudiantes.add(est1);
        listaEstudiantes.add(est2);
        listaEstudiantes.add(est3);
        listaEstudiantes.add(est4);
        listaEstudiantes.add(est5);
        
        // Crear 4 profesores
        Profesores prof1 = new Profesores("Roberto Garcia", "Calle 30", 3101112, 
                                          1985, 1052345, "Matematicas", 120, 25000);
        
        Profesores prof2 = new Profesores("Laura Velez", "Carrera 25", 3203334, 
                                          1990, 1063456, "Ciencias", 100, 30000);
        
        Profesores prof3 = new Profesores("Fernando Ruiz", "Avenida 10", 3155556, 
                                          1982, 1074567, "Español", 150, 28000);
        
        Profesores prof4 = new Profesores("Patricia Moreno", "Calle 40", 3007778, 
                                          1988, 1085678, "Ingles", 80, 35000);
        
        // Agregar a la lista
        listaProfesores.add(prof1);
        listaProfesores.add(prof2);
        listaProfesores.add(prof3);
        listaProfesores.add(prof4);
        
        System.out.println("✓ Datos creados:");
        System.out.println("  - " + listaEstudiantes.size() + " estudiantes");
        System.out.println("  - " + listaProfesores.size() + " profesores");
    }
    
    
    // REPORTE 1: Muestra TODOS los estudiantes

    public static void reporteEstudiantes(ArrayList<Estudiantes> lista) {
        System.out.println("Total: " + lista.size() + " estudiantes\n");
        
        // Recorrer la lista con un for
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("ESTUDIANTE #" + (i + 1));
            lista.get(i).mostrarDatos();
            System.out.println();
        }
    }
    
    

    // REPORTE 1 (SOBRECARGA): Filtra estudiantes
    // Este es el MISMO NOMBRE pero con DIFERENTES PARÁMETROS

    public static void reporteEstudiantes(ArrayList<Estudiantes> lista, boolean soloMenores) {
        int contador = 0;
        
        // Recorrer todos los estudiantes
        for (int i = 0; i < lista.size(); i++) {
            Estudiantes estudiante = lista.get(i);
            
            // Filtrar: solo mostrar si cumple la condición
            if (soloMenores && estudiante.menorEdad()) {
                contador++;
                System.out.println("ESTUDIANTE #" + contador);
                estudiante.mostrarDatos();
                System.out.println();
            }
        }
        
        if (contador == 0) {
            System.out.println("No hay estudiantes menores de edad.");
        } else {
            System.out.println("Total de menores: " + contador);
        }
    }
    
    

    // REPORTE 3: Profesores ordenados por salario

    public static void reporteProfesores(ArrayList<Profesores> lista) {
        System.out.println("Total: " + lista.size() + " profesores\n");
        
        // ORDENAR la lista por salario (de menor a mayor)
        // Usamos el método de la burbuja (simple de entender)
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - 1 - i; j++) {
                
                // Comparar salarios
                double salario1 = lista.get(j).pagoMensual();
                double salario2 = lista.get(j + 1).pagoMensual();
                
                // Si el primero es mayor, intercambiar
                if (salario1 > salario2) {
                    Profesores temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
        
        // Mostrar profesores ordenados
        double totalPrestaciones = 0;
        
        for (int i = 0; i < lista.size(); i++) {
            Profesores profesor = lista.get(i);
            
            System.out.println("PROFESOR #" + (i + 1) + " (Salario: $" + profesor.pagoMensual() + ")");
            profesor.mostrarDatos();
            
            // Sumar prestaciones
            totalPrestaciones = totalPrestaciones + profesor.prestacionesSociales();
            System.out.println();
        }
        
        // Mostrar el total de prestaciones
        System.out.println("========================================");
        System.out.println("TOTAL PRESTACIONES SOCIALES: $" + totalPrestaciones);
        System.out.println("========================================");
    }
}


// EXPLICACIÓN DE ESTA CLASE:
// 1. ArrayList guarda las listas de estudiantes y profesores
// 2. main() es el método principal que ejecuta todo
// 3. crearDatos() crea objetos de ejemplo
// 4. reporteEstudiantes(lista) muestra TODOS (versión 1)
// 5. reporteEstudiantes(lista, true) filtra MENORES (versión 2 - SOBRECARGA)
// 6. reporteProfesores() ordena por salario y calcula prestaciones totales
