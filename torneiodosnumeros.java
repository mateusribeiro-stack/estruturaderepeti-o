package estruturaderepeticao;

import java.util.Scanner;

public class torneiodosnumeros {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int pares = 0;
		int impares = 0;

		for (int i = 1; i <= 10; i++) {
		System.out.print("Digite o " + i + "º número: ");
		int numero = ler.nextInt();

		if (numero % 2 == 0) {
		pares++;
		} else {
		impares++;
		}
		}

		System.out.println("\nResultado:");
		System.out.println("Pares: " + pares);
		System.out.println("Ímpares: " + impares);

		if (pares > impares) {
		System.out.println("Os pares venceram!");
		} else if (impares > pares) {
		System.out.println("Os ímpares venceram!");
		} else {
		System.out.println("Empate!");
		}

		ler.close();
		}

		
	}


