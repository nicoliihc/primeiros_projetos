package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        int cultura1 = 0;
        int cultura2 = 0;
        int cultura3 = 0;

        int [][] produção = new int[4][3];
        System.out.println("\n--- Produção Agrícola por Mês e Cultura ---\n");

        for (int i = 0; i < produção.length; i++) {
            for (int j = 0; j < produção[i].length; j++) {
                System.out.print("Registre a produção do Mês " + (i + 1) + " e Cultura " + (j + 1) + ": ");
                produção[i][j] = entrada.nextInt();
            }
        }

        for (int i = 0; i < produção.length; i++) {
            cultura1 += produção[i][0];
            cultura2 += produção[i][1];
            cultura3 += produção[i][2];
        }

        System.out.println("\n--- Produção Total de cada Cultura ---");
        System.out.println("Cultura 1: " + cultura1);
        System.out.println("Cultura 2: " + cultura2);
        System.out.println("Cultura 3: " + cultura3);

    }
}
