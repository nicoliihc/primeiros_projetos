package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        calcularPotencia();
    }

    public static void calcularPotencia() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("\nDigite um número para ser a base:  ");
        int base = entrada.nextInt();


        System.out.println("Digite um número para ser o expoente:  ");
        int expoente = entrada.nextInt();


        System.out.println("Resultado: " + (Math.pow(base, expoente)));
    }
}
