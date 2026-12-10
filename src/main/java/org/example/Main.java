package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        int pomar1 = 0;
        int pomar2 = 0;
        int pomar3 = 0;
        int pomar4 = 0;

        int [][] producao_frutas = new int[4][12];
        System.out.println("\n--- Produção de Frutas Por Pomar ---\n");

        for (int i = 0; i < producao_frutas.length; i++) {
            for (int j = 0; j < producao_frutas[i].length; j++) {
                System.out.print("Registre a Proução de Frutas do Pomar " + (i + 1) + " no Mês " + (j + 1) + ": ");
                producao_frutas[i][j] = entrada.nextInt();
            }
        }

        for (int i = 0; i < producao_frutas.length; i++) {
            for (int j = 0; j < producao_frutas[i].length; j++) {
                if(i == 0){
                    pomar1 += producao_frutas[i][j];
                } else if (i == 1) {
                    pomar2 += producao_frutas[i][j];
                } else if (i == 2) {
                    pomar3 += producao_frutas[i][j];
                }else{
                    pomar4 += producao_frutas[i][j];
                }
            }
        }
        int maior_producao = pomar1;
        String maior_pomar = "Pomar 1";

        if (pomar2 > maior_producao) {
            maior_producao = pomar2;
            maior_pomar = "Pomar 2";
        }
        if (pomar3 > maior_producao) {
            maior_producao = pomar3;
            maior_pomar = "Pomar 3";
        }
        if (pomar4 > maior_producao) {
            maior_producao = pomar4;
            maior_pomar = "Pomar 4";
        }




        System.out.println("\n--- Produção Total de Frutas por Pomar ---");
        System.out.println("\nFrutas do Pomar 1: " + pomar1);
        System.out.println("Frutas do Pomar 2: " + pomar2);
        System.out.println("Frutas do Pomar 3: " + pomar3);
        System.out.println("Frutas do Pomar 4: " + pomar4);

        System.out.println("\nPomar com maior produção anual: " + maior_pomar + "\nProdução: " + maior_producao);
    }
}
