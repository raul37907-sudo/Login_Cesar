package persistencia;



	public class CifradoCesarCompleto {
		
	    public static String cifrar(String texto, int desplazamiento) {
	        StringBuilder resultado = new StringBuilder();
	        for (char c : texto.toCharArray()) {
	            if (c >= 32 && c <= 126) { // Rango de caracteres imprimibles
	                char cifrado = (char) (((c - 32 + desplazamiento) % 95) + 32);
	                resultado.append(cifrado);
	            } else {
	                resultado.append(c); // Mantiene caracteres fuera del rango
	            }
	        }
	        return resultado.toString();
	    }

	    public static String descifrar(String texto, int desplazamiento) {
	        return cifrar(texto, 95 - (desplazamiento % 95)); // Reversa del cifrado
	    }
	}



/* el puro  string  es inmutable ( cada modificacion creaun nnuevo  objeto  )
el  STRINGBUILDER PERMITE  MODIFICAR  EL  CONTENIDO  SIN  CREAR  NUEVOS OBJETOS 
ES MUTABLE , PUEDES AGREGAR  , ELIMINA O  CAMBIAR TEXTO SIN CREAR  NUEVAS INSTACIAS 
NO  SINCRONIZADO mas rapido  que  stringbuffer en  entornos  de un  solo  hilo  


para  el  flujo  de inserción de datos 

1 insertar  apps y  rol 
2 insertar en tabla cñlave  la  contraseña ya cifrada 

insert en usuarii con los id_app,  id rol y  id _pass}


HOly5*67+.
KRo|8-9:.1

 
*/