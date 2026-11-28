package com.krakedev.aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class TestAlienAI {
	
	private static final double DELTA = 0.0001;

	@Test
	void deberiaAsignarTamanioYColorCuandoElTamanioEstaEnRango() {
		// Valida que con un tamano valido se conserven tamano y color,
		// y que el alien nazca sin ojos, brazos, pies ni precio total.
		Alien alien = new Alien(15, "Morado");

		assertEquals(15, alien.getTamanio());
		assertEquals("Morado", alien.getColor());
		assertEquals(0, alien.getNumeroOjos());
		assertEquals(0, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
	}

	@Test
	void deberiaAjustarTamanioAlMinimoCuandoEsMenorACinco() {
		// Valida el ajuste automatico: 4 y valores negativos pasan a 5.
		Alien justoDebajo = new Alien(4, "Verde");
		Alien negativo = new Alien(-10, "Verde");

		assertEquals(5, justoDebajo.getTamanio());
		assertEquals(5, negativo.getTamanio());
	}

	@Test
	void deberiaAjustarTamanioAlMaximoCuandoEsMayorATreinta() {
		// Valida el ajuste automatico: 31 y valores muy grandes pasan a 30.
		Alien justoEncima = new Alien(31, "Azul");
		Alien enorme = new Alien(1000, "Azul");

		assertEquals(30, justoEncima.getTamanio());
		assertEquals(30, enorme.getTamanio());
	}

	@Test
	void deberiaRespetarLosLimitesExactosDelTamanio() {
		// Valida que 5 y 30 no se modifiquen.
		Alien minimo = new Alien(5, "Gris");
		Alien maximo = new Alien(30, "Gris");

		assertEquals(5, minimo.getTamanio());
		assertEquals(30, maximo.getTamanio());
	}

	@Test
	void deberiaCalcularPreciosBaseComoPorcentajeDelTamanio() {
		// Cuerpo 20%, extremidad 10% y ojo 5% del tamano (tamano 25).
		Alien alien = new Alien(25, "Naranja");

		assertEquals(5.0, alien.getPrecioCuerpo(), DELTA);
		assertEquals(2.5, alien.getPrecioExtremidad(), DELTA);
		assertEquals(1.25, alien.getPrecioOjo(), DELTA);
	}

	@Test
	void deberiaCalcularPreciosBaseConElTamanioYaAjustado() {
		// Con tamano 100 se ajusta a 30, por lo que los precios usan 30.
		Alien alien = new Alien(100, "Naranja");

		assertEquals(6.0, alien.getPrecioCuerpo(), DELTA);
		assertEquals(3.0, alien.getPrecioExtremidad(), DELTA);
		assertEquals(1.5, alien.getPrecioOjo(), DELTA);
	}

	@Test
	void deberiaAgregarBrazosYPiernasHastaElMaximoDeDiezExtremidades() {
		// Valida que brazos + piernas pueda llegar exactamente a 10.
		Alien alien = new Alien(20, "Verde");

		assertEquals(5, alien.getNumeroBrazos());
		assertEquals(5, alien.getNumeroPies());
	}

}
