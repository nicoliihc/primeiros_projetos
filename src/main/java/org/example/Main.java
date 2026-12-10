package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        int numero_par = 0;

        int [][] numeros = new int[3][3];

        System.out.println(" ");

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                System.out.println("Digite um valor para [" + (i+1) + "][" + (j+1) + "]:");
                numeros[i][j] = entrada.nextInt();

                if(numeros[i][j] % 2 == 0){
                    numero_par++;
                }
            }
        }

        System.out.println("\nQuantidade de elementos pares: " + numero_par);
    }
}
