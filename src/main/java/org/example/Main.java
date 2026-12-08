package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        double area1 = 0.0;
        double area2 = 0.0;
        double area3 = 0.0;
        double area4 = 0.0;

        double [][] quantidade_chuva = new double[7][4];
        System.out.println("\n--- Monitoramento de Chuvas ---\n");

        for (int i = 0; i < quantidade_chuva.length; i++) {
            for (int j = 0; j < quantidade_chuva[i].length; j++) {
                System.out.print("Registre a quantidade de chuva do dia " + (i + 1) + " na Àrea " + (j + 1) + ": ");
                quantidade_chuva[i][j] = entrada.nextInt();
            }
        }

        for (int i = 0; i < quantidade_chuva.length; i++) {
            for (int j = 0; j < quantidade_chuva[i].length; j++) {
                if(j == 0){
                    area1 += quantidade_chuva[i][j];
                } else if (j == 1) {
                    area2 += quantidade_chuva[i][j];
                } else if (j == 2) {
                    area3 += quantidade_chuva[i][j];
                }else {
                    area4 += quantidade_chuva[i][j];
                }
            }
        }

        System.out.println("\n--- Quantidade Total de Chuva por Àrea ---");
        System.out.println("Àrea 1: " + area1);
        System.out.println("Àrea 2: " + area2);
        System.out.println("Àrea 3: " + area3);
        System.out.println("Àrea 4: " + area4);

    }
}
