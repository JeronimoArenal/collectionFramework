package com.example;

import java.time.LocalDate;
import java.util.Comparator;

import lombok.Builder;

@Builder
public record Persona (String nombre,
                      String primerApellido,
                      String segundoApellido,
                      LocalDate fechaNacimiento,
                      Genero genero,
                      double salario)
    implements Comparable<Persona>
                      {

    //................................... M E T H O D S ...........................................
/*    @Override
    public int compareTo(Persona persona) {
        int cmpPrimerApellido = this.primerApellido()
                .compareTo(persona.primerApellido());
        int cmpSegundoApellido = this.segundoApellido()
                .compareTo(persona.segundoApellido());
        int cmpNombre = this.nombre()
                .compareTo(persona.nombre());
        return cmpPrimerApellido != 0 ? cmpPrimerApellido :
                cmpSegundoApellido != 0 ? cmpSegundoApellido : cmpNombre;
                          }
 */

 /*     @Override
      public int compareTo(Persona persona) {
            return Comparator.comparing(Persona::primerApellido)
                             .thenComparing(Persona::segundoApellido)
                             .thenComparing(Persona::nombre)
                             .compare(this, persona);
      }
 */
/*    @Override
    public int compareTo(Persona p) {
    	
    	//Resultado de la comparacion por el primer apellido de 2 personas
    	int cmpPrimerApellido = this.primerApellido
    			.compareTo(p.primerApellido());
    	int cmpSegundoApellido = this.segundoApellido
    			.compareTo(p.segundoApellido);
    	int cmpNombre = this.nombre
    			.compareTo(p.nombre());
          return cmpPrimerApellido != 0 ? cmpPrimerApellido :
        	  cmpSegundoApellido !=0 ? cmpSegundoApellido :
        		  cmpNombre;                   
    }
 */   
    //El mismo método pero inverso con Natural Order
	@Override
	public int compareTo(Persona p) {
	    // Invertimos el orden comparando el parámetro 'p' contra 'this'
	    int cmpPrimerApellido = p.primerApellido().compareTo(this.primerApellido);
	    
	    if (cmpPrimerApellido != 0) return cmpPrimerApellido;

	    int cmpSegundoApellido = p.segundoApellido().compareTo(this.segundoApellido);
	    if (cmpSegundoApellido != 0) return cmpSegundoApellido;

	    return p.nombre().compareTo(this.nombre);
	}
       

 }
