package org.example;

public class Main {
    static void main() {

        int soma = 0;

        int [] vetor = new int[5];
        vetor[0] = 8;
        vetor[1] = 7;
        vetor[2] = 9;
        vetor[3] = 10;
        vetor[4] = 6;

        for (int i = 0; i < vetor.length; i++) {
            soma += vetor[i];
        }
        System.out.println("\nSoma dos elementos: " + soma + "\nMédia dos elementos: " + (soma/5));
    }
}
