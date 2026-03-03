package ui;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

import pojos.CuentaBancaria;

public class Main {

	static Scanner in = new Scanner(System.in);

	public static void main(String[] args) {

		
		
		CuentaBancaria cb = new CuentaBancaria(0);

		boolean running = true;
		int opcion;

		while (running) {
			System.out.println("***************");
			System.out.println("PROGRAMA DEL BANCO");
			System.out.println("***************");
			System.out.println("1. Mostrar dinero");
			System.out.println("2. Depositar");
			System.out.println("3. Retirar");
			System.out.println("4. Salir");
			System.out.println("***************");

			System.out.print("Introduce tu opción(1-4): ");
			opcion = in.nextInt();

			switch (opcion) {
			case 1 -> cb.mostrarBalance();
			case 2 -> cb.depositar();
			case 3 -> cb.retirar();
			case 4 -> running = false;
			default -> System.out.println("INVALID CHOICE");
			}

			if (!running) {
				System.out.println("***************************");
				System.out.println("Muchas gracias.¡Tenga un buen día!");
				System.out.println("***************************");
			}

		}

	}

}
