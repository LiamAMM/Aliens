package com.krakedev.aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class TestExtremidadesJUnit {

	// Casos validos

	@Test
	public void testAgregarBrazosValido() {

		Alien verde = new Alien(20, "Verde");

		boolean resultado = verde.agregarBrazos(4);

		assertTrue(resultado);
		assertEquals(4, verde.getNumeroBrazos());
		assertEquals(0, verde.getNumeroPies());
	}

	@Test
	public void testAgregarPiernasValido() {

		Alien verde = new Alien(20, "Verde");

		boolean resultado = verde.agregarPiernas(2);

		assertTrue(resultado);
		assertEquals(2, verde.getNumeroPies());
		assertEquals(0, verde.getNumeroBrazos());
	}

	// Casos del limite

	@Test
	public void testAgregarBrazosHastaElLimite() {

		Alien azul = new Alien(15, "Azul");

		boolean resultado = azul.agregarBrazos(10);

		assertTrue(resultado);
		assertEquals(10, azul.getNumeroBrazos());
	}

	@Test
	public void testAgregarBrazosExcedeElLimite() {

		Alien azul = new Alien(15, "Azul");

		boolean resultado = azul.agregarBrazos(11);

		assertFalse(resultado);
		assertEquals(0, azul.getNumeroBrazos());
	}

	@Test
	public void testAgregarPiernasHastaElLimite() {

		Alien rojo = new Alien(15, "Rojo");

		boolean resultado = rojo.agregarPiernas(10);

		assertTrue(resultado);
		assertEquals(10, rojo.getNumeroPies());
	}

	@Test
	public void testAgregarPiernasExcedeElLimite() {

		Alien rojo = new Alien(15, "Rojo");

		boolean resultado = rojo.agregarPiernas(11);

		assertFalse(resultado);
		assertEquals(0, rojo.getNumeroPies());
	}

	@Test
	public void testAgregarCeroExtremidades() {

		Alien gris = new Alien(15, "Gris");

		assertTrue(gris.agregarBrazos(0));
		assertTrue(gris.agregarPiernas(0));
		assertEquals(0, gris.getNumeroBrazos());
		assertEquals(0, gris.getNumeroPies());
	}

	// Casos combinados

	@Test
	public void testAgregarBrazosYLuegoPiernasValido() {

		Alien verde = new Alien(20, "Verde");

		boolean brazos = verde.agregarBrazos(6);
		boolean piernas = verde.agregarPiernas(4);

		assertTrue(brazos);
		assertTrue(piernas);
		assertEquals(6, verde.getNumeroBrazos());
		assertEquals(4, verde.getNumeroPies());
	}

	@Test
	public void testAgregarBrazosYLuegoPiernasExcedeElTotal() {

		Alien verde = new Alien(20, "Verde");

		boolean brazos = verde.agregarBrazos(6);
		boolean piernas = verde.agregarPiernas(5);

		assertTrue(brazos);
		assertFalse(piernas);
		assertEquals(6, verde.getNumeroBrazos());
		assertEquals(0, verde.getNumeroPies());
	}

	@Test
	public void testAgregarPiernasYLuegoBrazosExcedeElTotal() {

		Alien verde = new Alien(20, "Verde");

		boolean piernas = verde.agregarPiernas(8);
		boolean brazos = verde.agregarBrazos(3);

		assertTrue(piernas);
		assertFalse(brazos);
		assertEquals(8, verde.getNumeroPies());
		assertEquals(0, verde.getNumeroBrazos());
	}

	@Test
	public void testAgregarVariasVecesHastaCompletarElLimite() {

		Alien verde = new Alien(20, "Verde");

		assertTrue(verde.agregarBrazos(2));
		assertTrue(verde.agregarPiernas(3));
		assertTrue(verde.agregarBrazos(5));
		assertFalse(verde.agregarPiernas(1));
		assertEquals(7, verde.getNumeroBrazos());
		assertEquals(3, verde.getNumeroPies());
	}
}
