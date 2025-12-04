package Trabalho;
// Essa é a classe principla que aparecerá na tela
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();

        while (true) {
            System.out.println("\n==== COFRINHO ====");
            System.out.println("1 - Adicionar moeda");
            System.out.println("2 - Remover moeda");
            System.out.println("3 - Listar moedas");
            System.out.println("4 - Calcular total convertido para real");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha: ");

            int opcao = sc.nextInt();

            if (opcao == 0) {
                System.out.println("Encerrando o programa...");
                break;
            }

            switch (opcao) {
                case 1:
                    System.out.println("Escolha a moeda: ");
                    System.out.println("1-Dólar; ");
                    System.out.println("2-Euro;  ");		
                    System.out.println("3-Real. ");
              
                    int tipo = sc.nextInt();
                    System.out.print("Informe o valor: ");
                    double valor = sc.nextDouble();

                    Moeda moeda = null;

                    if (tipo == 1) moeda = new Dolar(valor);
                    else if (tipo == 2) moeda = new Euro(valor);
                    else if (tipo == 3) moeda = new Real(valor);
                    else {
                        System.out.println("Tipo inválido!");
                        continue;
                    }

                    cofrinho.adicionar(moeda);
                    System.out.println("Moeda adicionada!");
                    break;

                case 2:
                    System.out.println("Escolha a moeda: 1-Dólar | 2-Euro | 3-Real");
                    tipo = sc.nextInt();
                    System.out.print("Informe o valor: ");
                    valor = sc.nextDouble();

                    if (tipo == 1) moeda = new Dolar(valor);
                    else if (tipo == 2) moeda = new Euro(valor);
                    else moeda = new Real(valor);

                    cofrinho.remover(moeda);
                    System.out.println("Moeda removida!");
                    break;

                case 3:
                    cofrinho.listagemMoedas();
                    break;

                case 4:
                    double total = cofrinho.totalConvertido();
                    System.out.printf("Total convertido em reais: R$ %.2f\n", total);
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}

