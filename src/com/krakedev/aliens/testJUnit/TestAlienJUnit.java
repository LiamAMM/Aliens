package com.krakedev.aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class TestAlienJUnit {

	@Test
	public void testAsignacionAtributos() {

		Alien verde = new Alien(20, "Verde");

		assertEquals(20, verde.getTamanio());
		assertEquals("Verde", verde.getColor());
		assertEquals(0, verde.getNumeroOjos());
		assertEquals(0, verde.getNumeroBrazos());
		assertEquals(0, verde.getNumeroPies());
	}

	@Test
	public void testTamanioMenorAlMinimo() {

		Alien azul = new Alien(2, "Azul");

		assertEquals(5, azul.getTamanio());
	}

	@Test
	public void testTamanioMayorAlMaximo() {

		Alien rojo = new Alien(50, "Rojo");

		assertEquals(30, rojo.getTamanio());
	}

	@Test
	public void testTamanioEnLosLimites() {

		Alien minimo = new Alien(5, "Gris");
		Alien maximo = new Alien(30, "Negro");

		assertEquals(5, minimo.getTamanio());
		assertEquals(30, maximo.getTamanio());
	}

	@Test
	public void testCalculoPrecios() {

		Alien verde = new Alien(20, "Verde");

		assertEquals(4.0, verde.getPrecioCuerpo(), 0.0001);
		assertEquals(2.0, verde.getPrecioExtremidad(), 0.0001);
		assertEquals(1.0, verde.getPrecioOjo(), 0.0001);
	}

	@Test
	public void testPreciosConTamanioAjustado() {

		Alien rojo = new Alien(50, "Rojo");

		assertEquals(6.0, rojo.getPrecioCuerpo(), 0.0001);
		assertEquals(3.0, rojo.getPrecioExtremidad(), 0.0001);
		assertEquals(1.5, rojo.getPrecioOjo(), 0.0001);
	}
}
