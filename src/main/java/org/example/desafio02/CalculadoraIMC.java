package org.example.desafio02;

import java.util.Scanner;

public class CalculadoraIMC {

    static void main() {

        Scanner teclado = new Scanner(System.in);

        double peso;
        double altura;

        System.out.println("Digite somente números décimais ou inteiros.");
        System.out.print("Digite seu peso: ");
        peso = teclado.nextDouble();

        System.out.print("Digite sua altura: ");
        altura = teclado.nextDouble();

        double imc = peso / (altura * altura);

        if (imc < 16) {
            System.out.println("Magreza grave");
            System.out.printf("IMC: %.2f", imc);
        } else if (imc > 16 && imc < 17) {
            System.out.println("Magreza moderada");
            System.out.printf("IMC: %.2f", imc);
        } else if (imc > 17 && imc < 18.5) {
            System.out.println("Magreza leve");
            System.out.printf("IMC: %.2f", imc);
        } else if (imc > 18.5 && imc < 25) {
            System.out.println("Saúdavel");
            System.out.printf("IMC: %.2f", imc);
        } else if (imc > 25 && imc < 30) {
            System.out.println("Sobrepeso");
            System.out.printf("IMC: %.2f", imc);
        } else if (imc > 30 && imc < 35) {
            System.out.println("Obesidade grau 1");
            System.out.printf("IMC: %.2f", imc);
        } else if (imc > 35 && imc < 40) {
            System.out.println("Obesidade grau 2");
            System.out.printf("IMC: %.2f", imc);
        } else if (imc > 40) {
            System.out.println("Obesidade grau 3");
            System.out.printf("IMC: %.2f", imc);
        } else {
            System.out.println("Não é permitido valores negativos ou zero. Tente novamente!");
        }

        teclado.close();
    }
}
