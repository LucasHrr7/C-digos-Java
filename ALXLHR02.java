package CALPECINU;

import java.util.Random;
import java.util.Scanner;

public class ALXLHR02{
    static void main() {
        System.out.println("******************************");
        System.out.println("* Aluno: Arthur Lago Ximenes e Lucas Henrique Rodrigues Rabelo - RA:0023569 -  0023598 *");
        System.out.println("* Classe: ALXLHR02 -  O Número Mágico DE CALPECINU                                     *");
        Scanner sc = new Scanner(System.in);
        Random gerador = new Random();

        int numeroMagico = gerador.nextInt(5) + 1;
        int palpite = 0;

        System.out.println("O mago diz: Tente adivinhar o número mágico entre 1 e 5!");

        while (palpite != numeroMagico) {
            System.out.print("Digite seu palpite: ");
            palpite = sc.nextInt();

            if (palpite != numeroMagico) {
                System.out.println("Errado! Tente de novo...");
            }
        }

        System.out.println("Parabéns! Você descobriu o número mágico!");

        sc.close();
    }
}