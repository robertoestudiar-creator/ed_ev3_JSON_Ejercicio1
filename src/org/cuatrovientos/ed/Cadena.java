package org.cuatrovientos.ed;

import java.util.Iterator;

public class Cadena {
	
	public int longitud(String cadena){
		return cadena.length();
	}
	
	public int vocales(String cadena) {
	    int cantidadVocales = 0;
	    String vocalesComprobar = "aeiouáéíóú";
	    String cadenaMinus = cadena.toLowerCase(); 

	    for (int i = 0; i < cadenaMinus.length(); i++) { 
	        for (int j = 0; j < vocalesComprobar.length(); j++) { 
	            if (vocalesComprobar.charAt(j) == cadenaMinus.charAt(i)) {
	                cantidadVocales++;
	                break;
	            }
	        }
	    }
	    return cantidadVocales;
	}
	
	public String invertir(String cadena) {
		String cadenaReves = "";
		
	    for (int i = cadena.length() - 1; i >= 0; i--) {
	        cadenaReves += cadena.charAt(i);
	    }
	    return cadenaReves;
	}
	
	public int contarLetra(String cadena, char caracter) {
		int contadorCaracteres = 0;
		
		for (int i = 0; i < cadena.length(); i++) {
			if(cadena.charAt(i)==caracter) {
				contadorCaracteres++;
			}
		}
			return contadorCaracteres;
	}
}
