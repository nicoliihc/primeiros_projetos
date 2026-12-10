package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        int maior_valor = 0;

        int [][] numeros = new int[3][3];

        System.out.println(" ");

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++){
                System.out.println("Digite um valor para [" + (i+1) + "][" + (j+1) + "]:");
                numeros[i][j] = entrada.nextInt();

                if (numeros[i][j] > maior_valor){
                    maior_valor = numeros[i][j];
                }
            }
        }
        System.out.println("\nO maior valor digitado é: " + maior_valor);
    }
}
