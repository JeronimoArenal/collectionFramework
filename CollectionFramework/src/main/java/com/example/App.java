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
        

    }
    
    public static void listaMethod() {
        //Creaccion de lista(collection) utilizando metodo add(), que es polimorfico
    	
    	//Si la lista de personas apunta a null, no podemos crear objetos porque bo hemos reservado
    	//espacio en la memoria
    	List<Persona> personas = null;
        //List<Persona> personas = new ArrayList<Persona>();
    	
        // 2. Añadimos personas usando el Builder de record
        Persona persona1 = Persona.builder()
                .nombre("Duglas")
                .primerApellido("Gonźalez")
                .segundoApellido("Villamizar")
                .fechaNacimineto(LocalDate.of(1995, Month.APRIL, 15))
                .genero(Genero.MASCULINO)
                .build();
        
        personas.add(persona1);

        
        // 2. Añadimos personas usando el Builder de tu record
/*        personas.add(Persona.builder()
                .nombre("Duglas")
                .primerApellido("Gonźalez")
                .segundoApellido("Villamizar")
                .fechaNacimineto(LocalDate.of(1995, Month.APRIL, 15))
                .genero(Genero.MASCULINO) // Asumiendo que Genero es un Enum
                .build());

        personas.add(Persona.builder()
                .nombre("Luis")
                .primerApellido("Pérez")
                .fechaNacimineto(LocalDate.of(1988, 10, 20))
                .genero(Genero.MASCULINO)
                .build());
        
        // 3. Imprimir la lista
        personas.forEach(p -> System.out.println(
        		p.nombre() + " " + 
        		p.primerApellido() + " " +
        		p.segundoApellido() + " " +
        		p.fechaNacimineto()
        		)
        	);
*/
        System.out.println(personas);
    	
    }
}
