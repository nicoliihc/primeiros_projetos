package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        System.out.println("\nInsira um valor inteiro para o Parâmetro 1: ");
        int c = entrada.nextInt();

        System.out.println("Insira um valor inteiro para o Parâmetro 2: ");
        int d = entrada.nextInt();

        System.out.println("\nO resultado é: " + somarParametrosComRetorno(c, d));
    }

    public static int somarParametrosComRetorno(int c, int d) {
        return c + d;
    }
}