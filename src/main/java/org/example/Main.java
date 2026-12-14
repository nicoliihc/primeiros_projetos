package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        calcularIMC();
    }

    public static void  calcularIMC() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o seu peso (kg):  ");
        double peso = entrada.nextDouble();

        System.out.println("Informe a sua altura (m):  ");
        double altura = entrada.nextDouble();

        System.out.println("O valor do seu IMC é: " + (peso/(altura*altura)) );
    }
}

