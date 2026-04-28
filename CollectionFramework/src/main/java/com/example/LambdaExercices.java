package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


/**
 * Los streams o tuberias tienen 3 pasos fundamentales:
 * 1º (.stream) Abrimos el grifo personas.stream()
 * 2º Operaciones intermedias: .filter, .map, .sorted, etc
 * 3º Operacion final o resultado .forEach, .toList, .count
 */

public class LambdaExercices {
	
    /**
     * El uso de la clase anonima es una exageracion si no se implementan varias variables, ni se va a implementar otra cosa que
     * no sea el método abstracto de la interface funcional Predicate.
     *
     * Expresiones Lambda
     * https://docs.oracle.com/javase/tutorial/java/javaOO/lambdaexpressions.html
     *
     * Es una expresión que representa la implementación del método abstracto de una Interface Funcional.
     * Funciona únicamente con Interfaces con 1 y solo 1 método abstracto siempre que los otros sean:
     * Métodos default: (Tienen lógica propia).
     * Métodos static: (Son herramientas de la interface).
     * Métodos heredados de Object: (Como equals o hashCode declarados en la interfaz)
     *
     * SCOPE
     * Variables Locales: Tanto las clases anónimas como las expresiones lambda solamente pueden capturar variables si son final o efectivamente final.
     * Atributos de Clase: Pueden acceder libremente a los atributos de la clase (this.xxxx) haciendo referencia al objeto contenedor
     *
     */

    //............................. ejemplo lambda ........................
    public static void ejemploLambda(List<Persona> personas) {
        personas.stream()
                .filter(p -> p.genero().equals(Genero.MASCULINO))
                .mapToDouble(p -> p.salario())
                .average()              //El método average devuelve Optional para proteger e codigo contra NullPointerexception
                                        //Es decir el metodo avisa que el resultado es opcional
                //.ifPresent(System.out::println);
                .ifPresent(avg -> System.out.println("\nFormula SIN var: \nsalario: " + avg));

        //Otra manera de extraerlo
        var optionalSalario = personas.stream()
                .filter(p -> p.genero().equals(Genero.MASCULINO))
                .mapToDouble(p -> p.salario())
                .average();
        double salarioMedio = 0.0;
        if(optionalSalario.isPresent()){
            salarioMedio = optionalSalario.getAsDouble();
        }
        System.out.println("Formula CON var \nsalario: " + salarioMedio);

        /* Metodo por referencia.
        Si la expresion lambda lo único que hace es invocar al metodo que realiza el trabajo, es más eficiente pasar por referencia
        la direccion de dicho método, como es el caso de mapToDouble que llo unico que hace es invocar all metodo que recupera
        el salario
         */
        var optionalSalario1 = personas.stream()
                .filter(p -> p.genero().equals(Genero.FEMENINO))
                .mapToDouble(Persona :: salario)
                .average().orElse(0);
        System.out.printf("Formula con var y referencia a método\nsalario: %.2f€%n", optionalSalario1);
    }

    /*
    Hasta el momento hemos creado colecciones List en este caso asignando en memoria a través de un array 
    con metodo add() que daría como resultado una coleccion de tamaño fijo con List.of
     */
    
    /*
    Object Ordering
    https://docs.oracle.com/javase/tutorial/collections/interfaces/order.html
     */

    public static List<String> listaInmutable = List.of("Jerónimo", "Duglas", "Carolina");
    
    //Error porque listaInmutable no implementa la interface Comparable
 /*   public static void ejemploLambda1(List<String> nombres) {
        Collections.sort(nombres);
        nombres.forEach(System.out::println);
    } 
 */ 
    //FUNCIONA (creamos una copia)
    public static void ejemploSortListaOrdenada(List<String> nombres) {
        List<String> copia = new ArrayList<>(nombres);  // Creamos una copia local que SÍ se puede ordenar
        Collections.sort(copia);
        copia.forEach(System.out::println);
    }
    
    // FUNCIONA (metodo sorted)
    public static List<String> ejemploSortedListaOrdenada() {
    	List<String> resultado = listaInmutable.stream()
                             .sorted()						//sorted crea una lista temporal
                             .collect(Collectors.toList());	//Empaquetamos los datos en una nueva List
        
        System.out.println("Lista con .sorted(): " + resultado); //Imprimimos antes de devolver
        
        return resultado;

    }
     
    
    /** Referencia a Métodos
     * Método de instancia de un objeto arbitrario:
     *     Sintaxis: Tipo :: nombreMetodo
     *     Ejemplo: Persona::salario (Equivale a p -> p.salario()).
     * Método estático:
     *     Sintaxis: Clase :: metodoEstatico
     *     Ejemplo: Integer::parseInt (Equivale a s -> Integer.parseInt(s)).
     * Método de instancia de un objeto específico:
     *     Sintaxis: instancia :: nombreMetodo
     *     Ejemplo: System.out::println (Equivale a x -> System.out.println(x)).
     * Referencia a un constructor:
     *     Sintaxis: Clase :: new
     *     Ejemplo: ArrayList::new (Equivale a () -> new ArrayList()).
     * @param personas
     */

    /*
    Reglas para poder usar ::
    Para poder sustituir una lambda por esta sintaxis de dos puntos, se deben cumplir

    Unicidad: La lambda debe consistir en una sola instrucción que sea la llamada a un método.
              Si hay cálculos, transformaciones extra o encadenamiento de métodos, 
              la referencia no sirve.

    Simplicidad: La lambda solo debe llamar a un método y nada más.
                 Si intentamos hacer algo como .map(p -> p.nombre().toUpperCase()), 
                 ya no se puede usar porque hay una operación extra (toUpperCase).
    Correspondencia: Java debe ser capaz de entender que el objeto que fluye por el Stream 
    			es el "dueño" del método.
     */   

}
