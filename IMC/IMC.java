import java.util.Scanner;

public class IMC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("Calculadora de IMC");
            System.out.println("Menu de Opções:");
            System.out.println("1. Calcular IMC");
            System.out.println("2. Sair");
            System.out.print("Escolha uma opção: ");

            
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        double peso = 0, altura = 0;

                        System.out.print("Digite seu peso (kg): ");
                        if (scanner.hasNextDouble()) {
                            peso = scanner.nextDouble();
                        } else {
                            System.out.println("Entrada inválida! Peso deve ser um número.");
                            scanner.next(); 
                            break;
                        }

                        System.out.print("Digite sua altura (m): ");
                        if (scanner.hasNextDouble()) {
                            altura = scanner.nextDouble();
                        } else {
                            System.out.println("Entrada inválida! Altura deve ser um número.");
                            scanner.next(); 
                            break;
                        }

                        double imc = peso / (altura * altura);
                        System.out.printf("Seu IMC é: ", imc);

                        if (imc < 18.5) {
                            System.out.println("Abaixo do peso");
                        } else if (imc < 24.9) {
                            System.out.println("Peso normal");
                        } else if (imc < 29.9) {
                            System.out.println("Sobrepeso");
                        } else {
                            System.out.println("Obesidade");
                        }
                        break;

                    case 2:
                        System.out.println("fim");
                        break;

                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } else {
                System.out.println("Entrada inválida! Digite um número.");
                scanner.next(); 
            }

        } while (opcao != 2);

        scanner.close();
    }
}