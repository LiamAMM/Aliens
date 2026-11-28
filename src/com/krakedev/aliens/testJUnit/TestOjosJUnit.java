package com.krakedev.aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class TestOjosJUnit {

	@Test
	public void testOjosTamanioPequenioHastaElLimite() {

		Alien chico = new Alien(10, "Verde");

		boolean resultado = chico.agregarOjos(3);

		assertTrue(resultado);
		assertEquals(3, chico.getNumeroOjos());
	}

	@Test
	public void testOjosTamanioPequenioExcedeElLimite() {

		Alien chico = new Alien(5, "Verde");

		boolean resultado = chico.agregarOjos(4);

		assertFalse(resultado);
		assertEquals(0, chico.getNumeroOjos());
	}

	@Test
	public void testOjosTamanioMedioLimiteInferior() {

		Alien medio = new Alien(11, "Azul");

		assertFalse(medio.agregarOjos(6));
		assertTrue(medio.agregarOjos(5));
		assertEquals(5, medio.getNumeroOjos());
	}

	@Test
	public void testOjosTamanioMedioLimiteSuperior() {

		Alien medio = new Alien(20, "Azul");

		assertTrue(medio.agregarOjos(5));
		assertEquals(5, medio.getNumeroOjos());
		assertFalse(medio.agregarOjos(1));
		assertEquals(5, medio.getNumeroOjos());
	}

	@Test
	public void testOjosTamanioGrandeLimiteInferior() {

		Alien grande = new Alien(21, "Rojo");

		assertFalse(grande.agregarOjos(8));
		assertTrue(grande.agregarOjos(7));
		assertEquals(7, grande.getNumeroOjos());
	}

	@Test
	public void testOjosTamanioGrandeMaximo() {

		Alien grande = new Alien(30, "Rojo");

		assertTrue(grande.agregarOjos(7));
		assertFalse(grande.agregarOjos(1));
		assertEquals(7, grande.getNumeroOjos());
	}

	@Test
	public void testOjosAcumuladosExcedenElLimite() {

		Alien chico = new Alien(8, "Gris");

		assertTrue(chico.agregarOjos(2));
		assertFalse(chico.agregarOjos(2));
		assertTrue(chico.agregarOjos(1));
		assertEquals(3, chico.getNumeroOjos());
	}

	@Test
	public void testOjosConTamanioAjustado() {

		Alien ajustado = new Alien(100, "Negro");

		assertTrue(ajustado.agregarOjos(7));
		assertEquals(7, ajustado.getNumeroOjos());
	}
}
