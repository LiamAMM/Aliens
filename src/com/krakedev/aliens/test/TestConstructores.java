package com.krakedev.aliens.test;

import com.krakedev.aliens.Alien;

public class TestConstructores {

	public static void main(String[] args) {
		
		System.out.println("-------ALIEN NORMAL-------");
		Alien verde = new Alien(20, "Verde");
		verde.imprimir();

		System.out.println("-------ALIEN PEQUENIO-------");
		Alien azul = new Alien(2, "Azul");
		azul.imprimir();

		System.out.println("-------ALIEN GRANDE-------");
		Alien rojo = new Alien(50, "Rojo");
		rojo.imprimir();

	}

}
