package com.amates.conversordemoedas;

import java.util.Scanner;

public class Conversor {

    static final double USD = 5.6;
    static final double EUR = 6.1;
    static final double JPY = 0.039;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double brlInput = brlInput(scanner);
        int currency = currencySelector(scanner);

        converter(brlInput, currency);
    }

    public static double brlInput(Scanner scanner) {
        System.out.println("Digite o valor em reais (BRL): ");
        double brlValue = scanner.nextDouble();

        return brlValue;
    }

    public static int currencySelector(Scanner scanner) {
        System.out.printf("%nSelecione a moeda para converter: %n1 - Dólar (USD) %n2 - Euro (EUR) %n3 - Iene (JPY) %n%nSua seleção: ");
        int currency = scanner.nextInt();
        scanner.close();

        return currency;
    }

    public static void converter(double brlInput, int currency) {
        double convertedValue = 0;

        switch (currency) {
            case 1:
                convertedValue = brlInput / USD;
                showUSD(convertedValue);
                break;
            case 2:
                convertedValue = brlInput / EUR;
                showEUR(convertedValue);
                break;
            case 3:
                convertedValue = brlInput / JPY;
                showJPY(convertedValue);
                break;
        }

        System.out.println(convertedValue);

    }

    public static void showUSD(double convertedValue) {
        System.out.printf("Valor convertido é de USD %.2f%n", convertedValue);
    }

    public static void showEUR(double convertedValue) {
        System.out.printf("Valor convertido é de EUR %.2f%n", convertedValue);
    }

    public static void showJPY(double convertedValue) {
        System.out.printf("Valor convertido é de JPY %.2f%n", convertedValue);
    }

}
