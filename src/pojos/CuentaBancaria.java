package pojos;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class CuentaBancaria {

	private double balance;

	private final String ruta = "target/logs.txt";

	public CuentaBancaria(double balance) {
		super();
		this.balance = balance;
		registrarLog("Inicio de sesión " + LocalDateTime.now().toString());
		
	}

	private void registrarLog(String mensaje) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {

			bw.newLine();
			bw.write(mensaje);

		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}

	public void mostrarBalance() {
		System.out.println("***************");
		System.out.printf("$%.2f\n", balance);

	}

	public void depositar() {
		double cant;
		
		System.out.print("Introduce la cantidad que quieras depositar(No puede ser un valor negativo o 0): ");

		cant = in.nextDouble();

		if (cant > 0) {

			System.out.println("Ingreso realizado correctamente");

			registrarLog("Deposito de " + cant + "€ realizado.");

			balance += cant;

		} else {

			System.out.println("Ingreso no válido");

		}

	}

	public void retirar() {
		double cant;

		System.out.print("Introduce la cantidad que quieras retirar(No puede ser un valor negativo o 0): ");

		cant = in.nextDouble();

		if (cant > balance) {
			cant = -1;
			System.out.println("No se puede retirar un importe superior al balance total.");
		}

		if (cant > 0) {

			System.out.println("Retirada realizada correctamente");

			registrarLog("Retirada de " + cant + "€ realizada.");

			balance -= cant;

		} else {

			System.out.println("Retirada no válida");

		}

	}

	static Scanner in = new Scanner(System.in);

}
