package com.krakedev.aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class TestPrecioTotalJUnit {

	@Test
	public void testPrecioTotalInicialEsCero() {

		Alien verde = new Alien(20, "Verde");

		assertEquals(0.0, verde.getPrecioTotal(), 0.0001);
	}

	@Test
	public void testPrecioTotalAlAgregarBrazos() {

		Alien verde = new Alien(20, "Verde");

		verde.agregarBrazos(3);

		assertEquals(10.0, verde.getPrecioTotal(), 0.0001);
	}

	@Test
	public void testPrecioTotalAlAgregarPiernas() {

		Alien verde = new Alien(20, "Verde");

		verde.agregarPiernas(2);

		assertEquals(8.0, verde.getPrecioTotal(), 0.0001);
	}

	@Test
	public void testPrecioTotalAlAgregarOjos() {

		Alien verde = new Alien(20, "Verde");

		verde.agregarOjos(4);

		assertEquals(8.0, verde.getPrecioTotal(), 0.0001);
	}

	@Test
	public void testPrecioTotalCombinado() {

		Alien verde = new Alien(20, "Verde");

		verde.agregarBrazos(2);
		verde.agregarPiernas(2);
		verde.agregarOjos(3);

		assertEquals(15.0, verde.getPrecioTotal(), 0.0001);
	}

	@Test
	public void testPrecioTotalNoCambiaSiNoSeAgregaBrazos() {

		Alien verde = new Alien(20, "Verde");
		verde.agregarBrazos(8);

		boolean resultado = verde.agregarBrazos(3);

		assertFalse(resultado);
		assertEquals(20.0, verde.getPrecioTotal(), 0.0001);
	}

	@Test
	public void testPrecioTotalNoCambiaSiNoSeAgregaPiernas() {

		Alien verde = new Alien(20, "Verde");
		verde.agregarPiernas(10);

		boolean resultado = verde.agregarPiernas(1);

		assertFalse(resultado);
		assertEquals(24.0, verde.getPrecioTotal(), 0.0001);
	}

	@Test
	public void testPrecioTotalNoCambiaSiNoSeAgregaOjos() {

		Alien chico = new Alien(10, "Azul");
		chico.agregarOjos(3);

		boolean resultado = chico.agregarOjos(1);

		assertFalse(resultado);
		assertEquals(3.5, chico.getPrecioTotal(), 0.0001);
	}

	@Test
	public void testCalcularPrecioTotalManual() {

		Alien rojo = new Alien(30, "Rojo");
		rojo.agregarBrazos(4);
		rojo.agregarPiernas(6);
		rojo.agregarOjos(7);

		rojo.calcularPrecioTotal();

		assertEquals(46.5, rojo.getPrecioTotal(), 0.0001);
	}

	@Test
	public void testPrecioTotalConTamanioAjustado() {

		Alien azul = new Alien(2, "Azul");

		assertTrue(azul.agregarBrazos(1));
		assertTrue(azul.agregarOjos(1));

		assertEquals(1.75, azul.getPrecioTotal(), 0.0001);
	}
}
