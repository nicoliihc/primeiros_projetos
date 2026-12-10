package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        int linha1 = 0;
        int linha2 = 0;
        int linha3 = 0;

        int [][] numeros = new int[3][3];

        System.out.println(" ");

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                System.out.println("Digite um valor para [" + (i+1) + "][" + (j+1) + "]:");
                numeros[i][j] = entrada.nextInt();

                if(i == 0){
                    linha1 += numeros[i][j];
                } else if (i == 1) {
                    linha2 += numeros[i][j];
                }else{
                    linha3 += numeros[i][j];
                }
            }
        }

        System.out.println("\n--- Soma dos Elementos de Cada Linha --- ");
        System.out.println("\nLinha 1: " + linha1 + "\nLinha 2: " + linha2 + "\nLinha 3: " + linha3);
    }
}
