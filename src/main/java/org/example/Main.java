package org.example;
import java.util.Scanner;


public class Main {
    static void main() {
        dobrar();
    }
    public static void dobrar() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("\nDigite um número inteiro: ");
        int a = entrada.nextInt();
        System.out.println("O dobro de " + a + " é: "+ a * 2);
    }
}
