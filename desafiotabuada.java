package estruturaderepeticao;

import java.util.Scanner;

public class desafiotabuada {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int numero = ler.nextInt();

		for (int i = 1; i <= 10; i++) {
		System.out.println(numero + " x " + i + " = " + (numero * i));
		}

		ler.close();
		}

		
	    }
	
	


