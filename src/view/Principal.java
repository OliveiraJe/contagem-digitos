package view;

import java.util.Scanner;

import controller.ContagemDigitosController;

public class Principal {

	public static void main(String[] args) {
		ContagemDigitosController contDig = new ContagemDigitosController();
		Scanner leia = new Scanner(System.in);

		int a;
		
		System.out.println("Digite um número inteiro: ");
		
		while(!leia.hasNextInt()) {
			System.out.println("Número inválido! Digite um valor inteiro!\n");
			System.out.println("Digite um número inteiro: ");
			leia.next();
		}
		
		a = leia.nextInt();
		
		int res = contDig.contagem(a);

		System.out.println("O número " + a + " possui " + res + " digitos. ");
		
		leia.close();
	}

}
