package com.example;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/**
 * El Framework de Collections
 * https://docs.oracle.com/javase/tutorial/collections/index.html
 * El Framework permite tratar todas las colecciones con los mismos métodos.
 */
public class App {
	
    public static void main(String[] args) {
    	 // 1. Instanciamos la clase (creamos el objeto)
    	//TraversingCollection travCol = new TraversingCollection();
    	//travCol.hola();
        //arrayNumerosEnteros();
        //listaMethod();
        //listaMethodBuilder();
        List<Persona> listaDePersonas = listaMethodBuilder(); 
        iteratorMethod(listaDePersonas);	//Se la pasamos al método del iterador

    }

    public static void arrayNumerosEnteros() {
        Integer[] arrayNumerosEnteros = {1, 2, 3, 4, 5};
        
        // Arrays.asList convierte el array en una lista de tamaño fijo
        List<Integer> numerosEnteros = Arrays.asList(arrayNumerosEnteros);
        
        //Una coleccion obtenida directamente a partir de un array es de tamaño fijo y bo se 
        //pueden añadir ni eliminar elementos, pero si modificar
        
        //numerosEnteros.add(6);
        
        System.out.println(numerosEnteros);

    }
    
    public static void listaMethod() {
        //Creaccion de lista(collection) utilizando metodo add(), que es polimorfico

    	/**
    	 * Se puede utilizar cualquiera de las dos expresiones. Y podemos utilizar var dentro de
    	 * un método por ser local
    	 */
        //List<Persona> personas = new ArrayList<>();
      var personas = new ArrayList<Persona>();
    	
        // 2. Añadimos personas
        var persona1 = Persona.builder()
                .nombre("Duglas")
                .primerApellido("Gonźalez")
                .segundoApellido("Villamizar")
                .fechaNacimiento(LocalDate.of(1995, Month.APRIL, 15))
                .genero(Genero.MASCULINO)
                .build();
        
        var persona2 = Persona.builder()
                .nombre("Carolina")
                .primerApellido("Garzón")
                .segundoApellido("Becerra")
                .fechaNacimiento(LocalDate.of(2000, Month.OCTOBER, 10))
                .genero(Genero.FEMENINO)
                .build();
        
        var persona3 = Persona.builder()
                .nombre("María")
                .primerApellido("Garzón")
                .segundoApellido("González")
                .fechaNacimiento(LocalDate.of(2005, Month.DECEMBER, 14))
                .genero(Genero.FEMENINO)
                .build();
        
        var persona4 = Persona.builder()
                .nombre("Jerónimo")
                .primerApellido("Arenal")
                .segundoApellido("Gómez")
                .fechaNacimiento(LocalDate.of(1989, Month.MAY, 22))
                .genero(Genero.MASCULINO)
                .build();
        
        
        personas.add(persona1);
        personas.add(persona2);
        personas.add(persona3);
        personas.add(persona4);

                 
        // 3. Imprimir la lista
        personas.forEach(p -> System.out.println(
        		p.nombre() + " " + 
        		p.primerApellido() + " " +
        		p.segundoApellido() + " " +
        		p.fechaNacimiento()
        		)
        	);

        System.out.println(personas);
    	
    }
    
    
    public static List<Persona>  listaMethodBuilder() {
    	
        /**
         * En lugar de llamar al metodo ad varias veces, es preferible agregar elementos a la lista
         * de la siguiente forma y no sería de tamaño fijo, ya que no se ha obtenido de un array.
         */
    	
        var personas = new ArrayList<Persona>();
        
        // 2. Añadimos personas usando el Builder record
        personas.add(Persona.builder()
                .nombre("Duglas")
                .primerApellido("Gonźalez")
                .segundoApellido("Villamizar")
                .fechaNacimiento(LocalDate.of(1995, Month.APRIL, 15))
                .genero(Genero.MASCULINO) // Asumiendo que Genero es un Enum
                .build());

        personas.add(Persona.builder()
                .nombre("Carolina")
                .primerApellido("Garzón")
                .segundoApellido("Becerra")
                .genero(Genero.FEMENINO)
                .fechaNacimiento(LocalDate.of(2000, Month.OCTOBER, 10))
                .build());
        
        personas.add(Persona.builder()
                .nombre("María")
                .primerApellido("Garzón")
                .segundoApellido("González")
                .fechaNacimiento(LocalDate.of(2005, Month.DECEMBER, 14))
                .genero(Genero.FEMENINO)
                .build());
        
        personas.add(Persona.builder()
                .nombre("Jerónimo")
                .primerApellido("Arenal")
                .segundoApellido("Gómez")
                .fechaNacimiento(LocalDate.of(1989, Month.MAY, 22))
                .genero(Genero.MASCULINO)
                .build());
        
        // 3. Imprimir la lista
        //.forEach
/*        personas.forEach(p -> System.out.println(
        		p.nombre() + " " + 
        		p.primerApellido() + " " +
        		p.segundoApellido() + " " +
        		p.fechaNacimiento()
        		)
        	);
        //For Each
        for (Persona p : personas) {
            System.out.println(p.nombre() + " " + 
            		p.primerApellido() + " " +
            		p.segundoApellido() + " " +
            		p.fechaNacimiento());
        }
        
        //Con referencia a método :: es un puntero directo a un método. Imprime lo mismo
        //que el último pero separando (forEach) cada onjeto
        personas.forEach(System.out::println);
        System.out.println(personas);
     */   
        return personas; // IMPORTANTE: añade esta línea al final
    }
    	
    
    /** Traversing Collections
     * https://docs.oracle.com/javase/tutorial/collections/interfaces/collection.html
     * Ver el documento ArraysenericsandCollection.pdf
     * 
     * Existen 3 formas de recorrer una colección. de las cuales, solamnete 1 permite eliminar 
     * elementos de una colección a la vez que se recorre.
     * 1º.- Utilizando la interface Iterator<E> que es la única forma de eliminar un elemento 
     * mientras se recorre
     * 2º.- Utilizando una sentencia for mejorada
     * 3º.- Utilizando operaciones de agregado es decir: Programación funcional, métodos de la
     * clase Stream, métodos por referencia y operaciones lambda.
     */
    

    public static void iteratorMethod(List<Persona> personas) {
        System.out.println("===== Listado Original ========");
        personas.forEach(System.out::println);
        
        //Recorremos la coleccion y eliminamos HOMBRE

        // 1º Forma: Usando Iterator para eliminar (Seguro)
 /*     Iterator<Persona> it = personas.iterator();
        while (it.hasNext()) {
            var p = it.next();	//Almaceno a la persona en p y puedes hacerle preguntas
            if (p.genero().equals(Genero.MASCULINO)) {
                it.remove(); // Eliminamos a los hombres
            }
        }
        
        //Para evaluar una única condición se puede hacer sin declarar variable
      Iterator<Persona> it = personas.iterator();
        while (it.hasNext()) {
        	if(it.next().genero().equals(Genero.MASCULINO)) {
                it.remove(); // Eliminamos a los hombres
            }
        }
  */     
        //Utilizando un iterador eliminar del listado de personas los hombres y el nombre tenga 
        //6 caracteres
        Iterator<Persona> it = personas.iterator();
        while (it.hasNext()) {
            Persona p = it.next(); 
            
            // 2. Verificamos: 
            // - Que no sea nula (opcional pero seguro)
            // - Que el género sea MASCULINO (forma segura a la izquierda)
            // - Que el nombre tenga 6 letras
            if (p.genero() != null && Genero.MASCULINO.equals(p.genero()) 
            		&& p.nombre().length() == 6) {
                it.remove(); 
            }
        }
       
        System.out.println("===== Listado tras eliminar Hombres (Iterator) ========");
        personas.forEach(System.out::println);
    }
    
}
