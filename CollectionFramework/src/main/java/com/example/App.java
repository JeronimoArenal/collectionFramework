package com.example;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * El Framework de Collections
 * https://docs.oracle.com/javase/tutorial/collections/index.html
 * El Framework permite tratar todas las colecciones con los mismos métodos.
 */
public class App {
    public static void main(String[] args) {
        arrayNumerosEnteros();
    }

    public static void arrayNumerosEnteros() {
        Integer[] arrayNumerosEnteros = {1, 2, 3, 4, 5};
        
        // Arrays.asList convierte el array en una lista de tamaño fijo
        List<Integer> numerosEnteros = Arrays.asList(arrayNumerosEnteros);
        
        //Una coleccion obtenida directamente a partir de un array es de tamaño fijo y bo se 
        //pueden añadir ni eliminar elementos, pero si modificar
        
        //numerosEnteros.add(6);
        
        System.out.println(numerosEnteros);
        
        listaMethod();
        listaMethodBuilder();
        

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
    
    
    public static void listaMethodBuilder() {
    	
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
        personas.forEach(p -> System.out.println(
        		p.nombre() + " " + 
        		p.primerApellido() + " " +
        		p.segundoApellido() + " " +
        		p.fechaNacimiento()
        		)
        	);

        System.out.println(personas);
    	
    }
}
