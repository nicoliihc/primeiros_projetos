package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        int[][] quantidade_focos = new int[5][5];
        int maiorFoco = -1;
        int linha = 0;
        int coluna = 0;

        System.out.println("\n---Controle de Pragas ---\n");

        for (int i = 0; i < quantidade_focos.length; i++) {
            for (int j = 0; j < quantidade_focos[i].length; j++) {
                System.out.print("Focos na região [" + (i+1) + "][" + (j+1) + "]: ");
                quantidade_focos[i][j] = entrada.nextInt();

                if (quantidade_focos[i][j] > maiorFoco) {
                    maiorFoco = quantidade_focos[i][j];
                    linha = (i+1);
                    coluna = (j+1);
                }
            }
        }

        System.out.println("\nRegião com maior quantidade de focos: [" + linha + "][" + coluna + "]");
        System.out.println("Quantidade de focos: " + maiorFoco);
    }
}
