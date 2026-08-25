package vitorphablo;

import java.util.Scanner;

// Alunos: Phablo Fonseca, Vitor Valentin

public class Principal {
    static int LIMITE_SAQUE_DIARIO = 1500;

    static double saldoUsuario = 0;
    static String senhaUsuario = "admin_123";
    static int tentativasLogin = 0;
    static Scanner scanner = new Scanner(System.in);
    static double sacouHoje = 0;

    static void main(String[] args) {
       inicio();
    }

    static void menuCaixa(){
        int opcao = 0;

        while(opcao != 4){
            System.out.println("=-=-= CAIXA ELETRÔNICO =-=-=");
            System.out.println("[1] - Consultar Saldo");
            System.out.println("[2] - Depositar");
            System.out.println("[3] - Sacar");
            System.out.println("[4] - Sair");

            System.out.printf("[?] Digite sua opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) System.out.printf("[+] Saldo atual: R$ %.2f\n", consultarSaldo());
            else if (opcao == 2) {
                System.out.printf("[?] Digite um valor para depositar: ");
                double valor = scanner.nextDouble();
                scanner.nextLine();

                depositarSaldo(valor);
            } else if (opcao == 3) {
                System.out.printf("[?] Digite um valor para sacar: ");
                double valor = scanner.nextDouble();
                scanner.nextLine();

                sacarSaldo(valor);
            } else if (opcao == 4) {
                System.out.println("[-] Saindo do sistema...");
            } else {
                System.out.println("[-] Opção inválida! Escolha uma das opções mostradas no menu!");
            }
        }
    }

    static void login(){
        while(tentativasLogin < 3){
            System.out.println("Insira sua senha: ");
            String senha = scanner.nextLine();

            if(!checarLogin(senha)){
                tentativasLogin++;
                System.out.println("Senha incorreta, tentativas restantes: " + (3 - tentativasLogin));
                continue;
            }

            System.out.println("Senha correta, entrando no sistema...");
            break;
        }
    }

    static void inicio(){
        login();
        if(tentativasLogin < 3) menuCaixa();
    }

    static double consultarSaldo() {
        return saldoUsuario;
    }

    static void depositarSaldo(double valor) {
        if (valor <= 0) {
            System.out.println("[-] Erro ao depositar saldo! Valor inválido, digite um número maior do que zero.");
            return;
        }

        saldoUsuario += valor;
        System.out.printf("[+] Você realizou um deposito de R$ %.2f\n", valor);
    }

    static void sacarSaldo(double valor) {
        if (valor <= 0){
            System.out.println("[-] Erro ao sacar saldo! Valor inválido, digite um número maior do que zero.");
            return;
        }

        if (valor > saldoUsuario) {
            System.out.println("[-] Erro ao sacar saldo! Saldo insuficiente!");
            return;
        }

        if (sacouHoje + valor > LIMITE_SAQUE_DIARIO) {
            System.out.println("[-] Erro ao sacar saldo! Limite de saque diário excedido!");
            return;
        }

        saldoUsuario -= valor;
        sacouHoje += valor;
        System.out.printf("[+] Você realizou saque de R$ %.2f\n", valor);
    }

    static boolean checarLogin(String senha) {
        return senha.equals(senhaUsuario);
    }
}