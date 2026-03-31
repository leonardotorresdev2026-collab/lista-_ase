package pctcase1;

import java.util.Scanner;

public class exercico1 {

    public static void main(String[] args) {

        Scanner receba = new Scanner(System.in);

        char opcao;
        int quantidade;
        double total = 0;

        System.out.println("MENU");
        System.out.println("A - Cafe (R$4)");
        System.out.println("B - Suco (R$6)");
        System.out.println("C - Sanduiche (R$10)");
        
        System.out.print("Escolha uma opcao: ");
        opcao = receba.next().toUpperCase().charAt(0); 
        System.out.print("Digite a quantidade: ");
        quantidade = receba.nextInt();

        switch (opcao) {
            case 'A':
                total = 4 * quantidade;
                System.out.println("Voce escolheu Cafe");
                break;

            case 'B':
                total = 6 * quantidade;
                System.out.println("Voce escolheu Suco");
                break;

            case 'C':
                total = 10 * quantidade;
                System.out.println("Voce escolheu Sanduiche");
                break;

            default:
                System.out.println("Opcao invalida");
                break;
        }

        if (opcao == 'A' || opcao == 'B' || opcao == 'C') {
            System.out.println("Total: R$ " + total);
        }

        receba.close();
    }
}
	
