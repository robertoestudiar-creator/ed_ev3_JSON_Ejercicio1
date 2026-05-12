package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CadenaTest {
	
	private Cadena cadena;

	@BeforeEach
	void setUp() throws Exception {
		cadena = new Cadena();
	}

	@Test
	void testLongitud() {
		int expected = 4;
		int actual = cadena.longitud("Hola");
		assertEquals(expected, actual);
		
		int expectedVacio = 0;
		int actualVacio = cadena.longitud("");
		assertEquals(expectedVacio, actualVacio);
	}

	@Test
	void testVocales() {
		int expected = 3;
		int actual = cadena.vocales("java ee");
		assertEquals(expected, actual);
		
		int expectedVacio = 0;
		int actualVacio = cadena.vocales("");
		assertEquals(expectedVacio, actualVacio);
	}

	@Test
	void testInvertir() {
		String expected = "aloh";
		String actual = cadena.invertir("hola");
		assertEquals(expected, actual);
		
		String expectedVacio = "";
		String actualVacio = cadena.invertir("");
		assertEquals(expectedVacio, actualVacio);
	}

	@Test
	void testContarLetra() {
		int expected = 2;
		int actual = cadena.contarLetra("casa", 'a');
		assertEquals(expected, actual);
		
		int expectedVacio = 0;
		int actualVacio = cadena.contarLetra("", 'z');
		assertEquals(expectedVacio, actualVacio);
	}
}