import java.util.Scanner;

public class completo {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("===== JAVA BÁSICO - PARTE 2 =====");
            for (int i = 1; i <= 15; i++) {
                System.out.println(i + " - Exercício " + i);
            }
            System.out.println("0 - Sair");
            System.out.print("Escolha um exercício: ");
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
        for (int numero = 1; numero <= 10; numero++) {
            if (numero == 6) break;
            System.out.println(numero);
        }
    }

    public static void exercicio2() {
        for (int numero = 1; numero <= 10; numero++) {
            if (numero == 5) continue;
            System.out.println(numero);
        }
    }

    public static void exercicio3() {
        for (int numero = 1; numero <= 20; numero++) {
            if (numero % 4 == 0) continue;
            System.out.println(numero);
        }
    }

    public static void exercicio4() {
        int[] valores = {10, 20, 30, 40, 50};
        System.out.println("Primeiro elemento: " + valores[0]);
    }

    public static void exercicio5() {
        String[] nomes = {"Ana", "Bruno", "Carla", "Diego"};
        System.out.println("Último nome: " + nomes[nomes.length - 1]);
    }

    public static void exercicio6() {
        int[] valores = {10, 20, 30};
        valores[1] = 99;
        for (int valor : valores) System.out.println(valor);
    }

    public static void exercicio7() {
        String[] cidades = {"São Paulo", "Santos", "Campinas", "Osasco", "Guarulhos", "Jundiaí"};
        System.out.println("Quantidade de cidades: " + cidades.length);
    }

    public static void exercicio8() {
        double[] notas = {7.5, 8.0, 6.5, 9.0, 10.0};
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Índice " + i + ": " + notas[i]);
        }
    }

    public static void exercicio9() {
        String[] produtos = {"Mouse", "Teclado", "Monitor", "Headset"};
        for (String produto : produtos) System.out.println(produto);
    }

    public static void exercicio10() {
        exibirMensagem();
        exibirMensagem();
        exibirMensagem();
    }

    private static void exibirMensagem() {
        System.out.println("Java Básico");
    }

    public static void exercicio11() {
        linha();
        System.out.println("Java Básico");
        linha();
    }

    private static void linha() {
        for (int i = 0; i < 30; i++) System.out.print("-");
        System.out.println();
    }

    public static void exercicio12() {
        saudar("Ana");
        saudar("Bruno");
        saudar("Carla");
    }

    private static void saudar(String nome) {
        System.out.println("Olá, " + nome + "!");
    }

    public static void exercicio13() {
        exibirAluno("Ana", 20);
        exibirAluno("Bruno", 22);
    }

    private static void exibirAluno(String nome, int idade) {
        System.out.println("Nome: " + nome + " | Idade: " + idade);
    }

    public static void exercicio14() {
        System.out.print("Digite um número inteiro: ");
        int numero = lerInteiro();
        System.out.println("Dobro: " + dobro(numero));
    }

    private static int dobro(int numero) {
        return numero * 2;
    }

    public static void exercicio15() {
        int idade = 20;
        if (idade >= 18) {
            int maioridade = idade;
            System.out.println("Variável do bloco: " + maioridade);
            System.out.println("Variável do método: " + idade);
        }
        System.out.println("A variável idade continua acessível: " + idade);
    }
}
