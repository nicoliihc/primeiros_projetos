package org.example;

public class Main {
    static void main() {

        int maior_valor = 0;
        int [] vetor = new int[5];
        vetor[0] = 12;
        vetor[1] = 45;
        vetor[2] = 8;
        vetor[3] = 90;
        vetor[4] = 23;

        for (int i = 0; i < vetor.length; i++) {
           if (vetor[i] > maior_valor){
               maior_valor = vetor[i];
           }
        }

        System.out.println("\nMaior valor: " + maior_valor);
    }
}
