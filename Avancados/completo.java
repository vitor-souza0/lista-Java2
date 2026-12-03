import java.util.Scanner;
import java.util.Arrays;

public class completo {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("===== JAVA BÁSICO - PARTE 2 | EXEMPLOS PROFISSIONAIS =====");
            for (int i = 1; i <= 15; i++) System.out.println(i + " - Exemplo profissional " + i);
            System.out.println("0 - Sair");
            System.out.print("Escolha um exemplo: ");
            opcao = lerInteiro();
            switch (opcao) {
                case 1: exercicio1(); break;
                case 2: exercicio2(); break;
                case 3: exercicio3(); break;
                case 4: exercicio4(); break;
                case 5: exercicio5(); break;
                case 6: exercicio6(); break;
                case 7: exercicio7(); break;
                case 8: exercicio8(); break;
                case 9: exercicio9(); break;
                case 10: exercicio10(); break;
                case 11: exercicio11(); break;
                case 12: exercicio12(); break;
                case 13: exercicio13(); break;
                case 14: exercicio14(); break;
                case 15: exercicio15(); break;
                case 0: System.out.println("Programa encerrado."); break;
                default: System.out.println("Opção inválida.");
            }
            System.out.println();
        } while (opcao != 0);
    }

    private static int lerInteiro() {
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número inteiro válido: ");
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public static void exercicio1() {
        String[] pedidos = {"P-1001", "P-1002", "P-1003", "P-1004"};
        for (String pedido : pedidos) {
            if (pedido.equals("P-1003")) break;
            System.out.println("Pedido encaminhado: " + pedido);
        }
    }

    public static void exercicio2() {
        String[] status = {"PAGO", "CANCELADO", "PAGO", "PENDENTE"};
        for (int i = 0; i < status.length; i++) {
            if (status[i].equals("CANCELADO")) continue;
            System.out.println("Registro processado: " + status[i]);
        }
    }

    public static void exercicio3() {
        int[] codigos = {101, 102, 104, 108, 112, 115, 120};
        for (int codigo : codigos) {
            if (codigo % 4 == 0) continue;
            System.out.println("Código válido para análise: " + codigo);
        }
    }

    public static void exercicio4() {
        String[] clientes = {"Ana Souza", "Bruno Lima", "Carla Reis", "Diego Alves", "Eva Costa"};
        System.out.println("Primeiro cliente da fila: " + clientes[0]);
    }

    public static void exercicio5() {
        String[] etapas = {"Recebido", "Separação", "Expedição", "Entregue"};
        System.out.println("Última etapa: " + etapas[etapas.length - 1]);
    }

    public static void exercicio6() {
        int[] estoque = {10, 20, 30};
        estoque[1] = 99;
        for (int quantidade : estoque) System.out.println("Estoque: " + quantidade);
    }

    public static void exercicio7() {
        String[] filiais = {"São Paulo", "Santos", "Campinas", "Osasco", "Guarulhos", "Jundiaí"};
        System.out.println("Filiais monitoradas: " + filiais.length);
    }

    public static void exercicio8() {
        double[] vendas = {1250.50, 980.00, 1740.25, 860.00, 2100.00};
        for (int i = 0; i < vendas.length; i++) {
            System.out.println("Filial " + (i + 1) + ": R$ " + vendas[i]);
        }
    }

    public static void exercicio9() {
        String[] produtos = {"Notebook", "Monitor", "Teclado", "Mouse"};
        for (String produto : produtos) System.out.println("Produto disponível: " + produto);
    }

    public static void exercicio10() {
        imprimirCabecalho();
        imprimirCabecalho();
        imprimirCabecalho();
    }

    private static void imprimirCabecalho() {
        System.out.println("RELATÓRIO OPERACIONAL");
    }

    public static void exercicio11() {
        linhaRelatorio();
        System.out.println("Resumo diário de vendas");
        linhaRelatorio();
    }

    private static void linhaRelatorio() {
        for (int i = 0; i < 40; i++) System.out.print("=");
        System.out.println();
    }

    public static void exercicio12() {
        exibirCliente("CL-100", "Ana Souza");
        exibirCliente("CL-101", "Bruno Lima");
        exibirCliente("CL-102", "Carla Reis");
    }

    private static void exibirCliente(String codigo, String nome) {
        System.out.println(codigo + " | " + nome);
    }

    public static void exercicio13() {
        exibirProduto("PR-01", "Teclado", 89.90);
        exibirProduto("PR-02", "Mouse", 49.90);
    }

    private static void exibirProduto(String codigo, String nome, double preco) {
        System.out.printf("%s | %s | R$ %.2f%n", codigo, nome, preco);
    }

    public static void exercicio14() {
        System.out.print("Informe o valor da venda: ");
        double valor = lerDecimal();
        System.out.printf("Valor com taxa de serviço: R$ %.2f%n", calcularTotalComTaxa(valor));
    }

    private static double lerDecimal() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Digite um valor válido: ");
            scanner.nextLine();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }

    private static double calcularTotalComTaxa(double valor) {
        if (valor < 0) throw new IllegalArgumentException("Valor não pode ser negativo.");
        return valor * 1.05;
    }

    public static void exercicio15() {
        int limiteDiario = 100;
        if (limiteDiario > 0) {
            int vagasDisponiveis = limiteDiario - 12;
            System.out.println("Vagas disponíveis: " + vagasDisponiveis);
        }
        System.out.println("Limite diário configurado: " + limiteDiario);
    }
}
