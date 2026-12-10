package org.example;

import java.util.Scanner;

public class Main {
     static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[][] numeros = new int[3][3];
        boolean numero_oito = false;

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                System.out.println(" ");
                System.out.println("Digite um valor para [" + (i+1) + "][" + (j+1) + "]:");
                numeros[i][j] = entrada.nextInt();
            }
        }

         System.out.println(" ");

         for (int i = 0; i < numeros.length; i++) {
             for (int j = 0; j < numeros[i].length; j++) {
                 if (numeros[i][j] == 8) {
                     numero_oito = true;
                     System.out.println("O número 8 está presente.");
                 }else {
                     System.out.println("O número 8 não está presente. ");
                 }
             }
         }

         if (numero_oito){
             System.out.println("\nO número 8 FOI ENCONTRADO!");
         }else {
             System.out.println("\nO número 8 NÃO FOI ENCONTRADO!");
         }

     }
}