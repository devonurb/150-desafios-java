package org.example.desafio03;

import java.util.Scanner;

public class ConversorUnidades {

    static void main() {

        Scanner teclado = new Scanner(System.in);

        while (true) {

            System.out.println("===== CONVERSOR DE UNIDADES =====");
            System.out.println("1 - Conversor de km para metros");
            System.out.println("2 - Conversor de metros para km");
            System.out.println("3 - Conversor de kg para gramas");
            System.out.println("4 - Conversor de gramas para kg");
            System.out.println("5 - Conversor de celsius para fahrenheit");
            System.out.println("6 - Conversor de fahrenheit para celsius");
            System.out.println("0 - Sair");

            int opcao = 0;
            double km = 1000.0;
            double metros = 150.0;
            double kg = 1000.0;
            double gramas = 200.0;
            double celsius = 25.0;
            double fahrenheit = 73.5;

            System.out.print("Selecione uma opção do menu: ");
            opcao = teclado.nextInt();

            switch (opcao) {
                case 1:
                    double kmParaMetros = km * metros;
                    System.out.println("Km em metros: " + kmParaMetros);
                    break;
                case 2:
                    double metrosParaKm = metros / km;
                    System.out.println("Metros em km: " + metrosParaKm);
                    break;
                case 3:
                    double kgParaGramas = kg * gramas;
                    System.out.println("Kg para gramas: " + kgParaGramas);
                    break;
                case 4:
                    double gramasParaKg = gramas / kg;
                    System.out.println("Gramas para kg: " + gramasParaKg);
                    break;
                case 5:
                    double celsiusParaFahrenheit = (fahrenheit - 32) * 5 / 9;
                    System.out.println("Celsius para fahrenheit: " + celsiusParaFahrenheit);
                    break;
                case 6:
                    double FahrenheitParaCelsius = (celsius * 9 / 5) + 32;
                    System.out.println("Fahrenheit para celsius: " + FahrenheitParaCelsius);
                    break;
                case 0:
                    teclado.close();
                default:
                    System.out.println("Digite somente números inteiros de 1 a 6 ou 0 para sair. Tente novamente!");
            }

        }

    }
}
