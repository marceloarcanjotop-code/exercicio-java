import java.util.Scanner;
import java.util.ArrayList;

public class Exercicios {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Saudação");
            System.out.println("2 - Soma de dois números");
            System.out.println("3 - Média de 3 números");
            System.out.println("4 - Tabuada");
            System.out.println("5 - Par ou Ímpar");
            System.out.println("6 - Contar Vogais");
            System.out.println("7 - Lista N números (maior, menor, média)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {

                case 1:
                    System.out.print("Digite seu nome: ");
                    String nome = sc.nextLine();
                    System.out.println("Olá, " + nome + "! Seja bem-vindo!");
                    break;

                case 2:
                    System.out.print("Digite o primeiro número: ");
                    double n1 = sc.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    double n2 = sc.nextDouble();
                    System.out.println("A soma é: " + (n1 + n2));
                    break;

                case 3:
                    System.out.print("Digite o primeiro número: ");
                    double a = sc.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    double b = sc.nextDouble();
                    System.out.print("Digite o terceiro número: ");
                    double c = sc.nextDouble();
                    System.out.println("A média é: " + ((a + b + c) / 3));
                    break;

                case 4:
                    System.out.print("Digite um número: ");
                    int numero = sc.nextInt();
                    for (int i = 1; i <= 10; i++) {
                        System.out.println(numero + " x " + i + " = " + (numero * i));
                    }
                    break;

                case 5:
                    System.out.print("Digite um número inteiro: ");
                    int num = sc.nextInt();
                    if (num % 2 == 0) {
                        System.out.println("O número é PAR");
                    } else {
                        System.out.println("O número é ÍMPAR");
                    }
                    break;

                case 6:
                    System.out.print("Digite uma frase: ");
                    String frase = sc.nextLine().toLowerCase();
                    int contador = 0;

                    for (int i = 0; i < frase.length(); i++) {
                        char letra = frase.charAt(i);
                        if (letra == 'a' || letra == 'e' || letra == 'i'
                                || letra == 'o' || letra == 'u') {
                            contador++;
                        }
                    }

                    System.out.println("Quantidade de vogais: " + contador);
                    break;

                case 7:
                    System.out.print("Quantos números você quer digitar? ");
                    int n = sc.nextInt();

                    ArrayList<Double> lista = new ArrayList<>();
                    double soma = 0;

                    for (int i = 0; i < n; i++) {
                        System.out.print("Digite um número: ");
                        double valor = sc.nextDouble();
                        lista.add(valor);
                        soma += valor;
                    }

                    double maior = lista.get(0);
                    double menor = lista.get(0);

                    for (double valor : lista) {
                        if (valor > maior) maior = valor;
                        if (valor < menor) menor = valor;
                    }

                    System.out.println("Maior número: " + maior);
                    System.out.println("Menor número: " + menor);
                    System.out.println("Média: " + (soma / n));
                    break;

                case 0:
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
1