package pctcase2;

import java.util.Scanner;

public class exercicio2 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		char option;
		double preco = 0;
		int Quantidade;
		double desc;

		System.out.println("MENU SESI LANCHES");
		System.out.println(" a- Hambúrguer (R$15");
		System.out.println(" b- Pizza (R$20");
		System.out.println(" c- Refrigerante(R$5");
		System.out.println("ESCOLHA A OPÇAO ");

		option = receba.next().charAt(0);
		System.out.println("Digite a Quantidade");
		Quantidade = receba.nextInt();

		switch (option) {
		case 'a':
			preco = 15 * Quantidade;
			break;
		case 'b':
			preco = 20 * Quantidade;
			break;
		case 'c':
			preco = 5 * Quantidade;
			break;
		default:
			System.out.println("opção invalida");

		}

		System.out.println();
		if (Quantidade >= 3) {
			desc =  preco *0.10;
			System.out.println("Total a pagar " + (preco-desc));
		} else {

			System.out.println("Total a pagar com desconto " + preco);
		}

	}

}
	


