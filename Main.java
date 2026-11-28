import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Calculadora calc = new Calculadora();
        int opcao;

        do {
            System.out.println("\n=== CALCULADORA BÁSICA ===");
            System.out.println("1 - Somar");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();

            if (opcao >= 1 && opcao <= 4) {
                System.out.print("Digite o primeiro número: ");
                double n1 = entrada.nextDouble();
                System.out.print("Digite o segundo número: ");
                double n2 = entrada.nextDouble();

                try {
                    double resultado = 0;
                    switch (opcao) {
                        case 1: resultado = calc.somar(n1, n2); break;
                        case 2: resultado = calc.subtrair(n1, n2); break;
                        case 3: resultado = calc.multiplicar(n1, n2); break;
                        case 4: resultado = calc.dividir(n1, n2); break;
                    }
                    System.out.println("Resultado: " + resultado);
                } catch (ArithmeticException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            } else if (opcao != 0) {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        System.out.println("Programa encerrado.");
        entrada.close();
    }
}