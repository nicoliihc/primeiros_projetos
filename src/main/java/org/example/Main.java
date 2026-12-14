package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        calcularFatorial();
    }

    public static void calcularFatorial() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("\nDigite um número inteiro positivo:  ");
        int numero = entrada.nextInt();

        long fatorial = 1;
        while (numero > 1) {
            fatorial *= numero;
            numero--;
        }

        System.out.println("Resultado: " + fatorial);
    }
}
