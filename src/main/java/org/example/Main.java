package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        double linha1 = 0.0;
        double linha2 = 0.0;
        double linha3 = 0.0;
        double linha4 = 0.0;
        double linha5 = 0.0;
        double linha6 = 0.0;

        double [][] indice_solo = new double[6][6];
        System.out.println("\n--- Mapa de Fertilidade do Solo ---\n");

        for (int i = 0; i < indice_solo.length; i++) {
            for (int j = 0; j < indice_solo[i].length; j++) {
                System.out.print("Registre o Ìndice de Fertilidade de Solo [" + (i + 1) + "][" + (j + 1) + "]: ");
                indice_solo[i][j] = entrada.nextDouble();
            }
        }

        for (int i = 0; i < indice_solo.length; i++) {
            for (int j = 0; j < indice_solo[i].length; j++) {
                if(i == 0){
                    linha1 += indice_solo[i][j];
                } else if (i == 1) {
                    linha2 += indice_solo[i][j];
                } else if (i == 2) {
                    linha3 += indice_solo[i][j];
                } else if (i == 3) {
                    linha4 += indice_solo[i][j];
                } else if (i == 4) {
                    linha5 += indice_solo[i][j];
                }else{
                    linha6 += indice_solo[i][j];
                }
            }
        }

        System.out.println("\n--- Média de Fertilidade de Cada Linha ---");
        System.out.println("Média da Linha 1: " + (linha1/6));
        System.out.println("Média da Linha 2: " + (linha2/6));
        System.out.println("Média da Linha 3: " + (linha3/6));
        System.out.println("Média da Linha 4: " + (linha4/6));
        System.out.println("Média da Linha 5: " + (linha5/6));
        System.out.println("Média da Linha 6: " + (linha6/6));

    }
}
