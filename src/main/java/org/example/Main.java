package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        converterCelsiusParaFahrenheit();
    }

    public static void converterCelsiusParaFahrenheit() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe um valor em Graus Celsius: ");
        double c = entrada.nextDouble();
        System.out.println("Graus em Fahrenheit: " + (c * 1.8 + 32) + "°F");
    }
}
