package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        int soma = 0;

        int [][] numeros = new int[3][3];

        System.out.println(" ");

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++){
                System.out.println("Digite um valor para [" + (i+1) + "][" + (j+1) + "]:");
                numeros[i][j] = entrada.nextInt();
                soma += numeros[i][j];
            }
        }
        System.out.println("\nSoma dos elementos: " + soma);
    }
}
