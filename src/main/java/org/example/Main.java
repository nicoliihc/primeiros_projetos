package org.example;

public class Main {
    static void main() {

        int numero_par = 0;
        int [] vetor = new int[6];
        vetor[0] = 4;
        vetor[1] = 7;
        vetor[2] = 8;
        vetor[3] = 11;
        vetor[4] = 16;
        vetor[5] = 20;

        for (int i = 0; i < vetor.length; i++) {
           if (vetor[i] % 2 == 0){
               numero_par++;
           }
        }

        System.out.println("\nQuanidade de elementos que são pares: " + numero_par);
    }
}
