package org.example;

public class Main {
    static void main() {

        int soma_vetor = 0;
        int [] vetor = new int[5];
        vetor[0] = 10;
        vetor[1] = 20;
        vetor[2] = 30;
        vetor[3] = 40;
        vetor[4] = 50;

        for (int i = 0; i < vetor.length; i++) {
           soma_vetor += vetor[i];
        }

        System.out.println("\nSoma dos elementos dos vetores: " + soma_vetor);
    }
}
