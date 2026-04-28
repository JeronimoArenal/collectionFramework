package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OrderingMethods {
	
	/**
	 * El método sort pierde el orden original de la lista. Ahorra memoria
	 * El método sorted mantienela lista original o bloqueada(List.of) y crea una 
	 * copia que es la que se recupera con .collect(Collect.toList()).- MUTABLE
	 * o .toList() .- INMUTABLE
	 * @param personas
	 * @return
	 */

    //............. MÉTODOS BASADOS EN ENUM (STREAMS) .................
	
    //El listado de personas ordenarlo sin modificar el Orden Natural por genero y salario, 
    //mostrando primero los que tiene mayor salario.

    //Método getOrden() definido en el Enum
    public static List<Persona> ordenarPorGeneroOrderYSalarioDesc(List<Persona> personas) {
        List<Persona> resultado = personas.stream()
                .sorted(Comparator
                		//Ordenamos .comparing() las personas por el valor de las constantes del enum
                        .comparing((Persona p) -> p.genero().getOrden())
                        //Ordenamos .thenComparing() cuando el género es el mismo, por salario, de mayour a menor .reversed()
                        .thenComparing(Comparator.comparingDouble(Persona::salario).reversed())
                )
                //Metemos el resultado en una nueva lista .collect(tolist)
                .collect(Collectors.toList());

        System.out.println("--- Lista Ordenada (Genero Order + Salario DESC) ---");
        resultado.forEach(System.out::println);
        return resultado;
    }

    // Usa el orden natural de declaración del Enum
    public static List<Persona> ordenarPorGeneroNaturalYSalarioDesc(List<Persona> personas) {
        List<Persona> resultado = personas.stream()
                .sorted(Comparator
                        .comparing(Persona::genero)
                        .thenComparing(Comparator.comparingDouble(Persona::salario).reversed())
                )
                .collect(Collectors.toList());

        System.out.println("--- Lista Ordenada (Genero Natural + Salario DESC) ---");
        resultado.forEach(System.out::println);
        return resultado;
    }

    //................ VARIANTES DE SALARIO (MODIFICAN LA LISTA) .................
    
    // Opción: Comparator moderno con reversed()
    public static void salarioDescReversed(List<Persona> personas) {
        personas.sort(Comparator
        		.comparingDouble(Persona::salario).reversed());

        imprimir(personas);
    }

    // Opción: Collections.sort con Comparator directo
    public static void salarioDescCollectionsReversed(List<Persona> personas) {
        Collections.sort(personas, Comparator
        		.comparingDouble(Persona::salario)
        		.reversed());
        
        imprimir(personas);
    }

    // Opción: Lambda manual con Double.compare (Ascendente) - Rápido y eficiente porque no crea objetos nuevos
    //Trabaja directamente con valores primitivos (double). y simplemente compara los dos números.
    public static void salarioAscManual(List<Persona> personas) {
        personas.sort((p1, p2) -> Double.compare(p1.salario(), p2.salario()));
        
        imprimir(personas);
    }

    // Opción: Lambda manual con Double.valueOf y compareTo
    //Más lento es necesario que el número sea un objeto, así que Double.valueOf() 
    //convierte el double (primitivo) en un objeto de la clase Double.
    public static void salarioAscValueOfCompareTo(List<Persona> personas) {
        personas.sort((p1, p2) -> Double.valueOf(p1.salario())
        		.compareTo(p2.salario()));
        
        imprimir(personas);
    }

    //.......... NACIMIENTO Y ORDEN NATURAL DEL RECORD .............

    // Orden por Apellidos/Nombre (usa el compareTo del Record)
    public static void porOrdenNaturalRecord(List<Persona> personas) {
        Collections.sort(personas);		//Utilizamos compareTo() del record Persona
        
        imprimirPersona(personas);
    }

    // Orden por Nacimiento usando Copia (Seguro para List.of)
    public static void nacimientoConCopia(List<Persona> lista) {
        List<Persona> copia = new ArrayList<>(lista);
        copia.sort((p1, p2) -> p1.fechaNacimiento().compareTo(p2.fechaNacimiento()));
        imprimirConNacimiento(copia);
    }

    //................MÉTODOS DE IMPRESIÓN ...............
    public static void imprimirPersona(List<Persona> personas) {
        System.out.println("\n--- Listado Completo de Personas ---");
        personas.forEach(p -> {
            System.out.println(
                p.nombre() + " " + p.primerApellido() + " " + p.segundoApellido() +
                " | Fecha: " + p.fechaNacimiento() +
                " | Género: " + p.genero() +
                " | Salario: " + p.salario() + "€"
            );
        });
    }

    public static void imprimir(List<Persona> personas) {
        personas.forEach(p -> System.out.println(p.nombre() + " - " + p.salario()));
    }

    public static void imprimirConNacimiento(List<Persona> personas) {
        personas.forEach(p -> System.out.println(p.nombre() + " nació el: " + p.fechaNacimiento()));
    }
}
