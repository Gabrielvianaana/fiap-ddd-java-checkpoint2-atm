package br.com.fiapbank.presentation;

import java.math.BigDecimal;
import java.util.Scanner;

public class InputCapture {
    private Scanner scanner;

    public InputCapture() {
        this.scanner = new Scanner(System.in);
    }

    public String capturarNomeCompleto() {
        System.out.print("Digite seu nome completo: ");
        return scanner.nextLine().trim();
    }

    public String capturarSenha() {
        System.out.print("Digite sua senha: ");
        return scanner.nextLine();
    }

    public String capturarSenhaLogin() {
        System.out.print("Digite sua senha para acessar: ");
        return scanner.nextLine();
    }

    public Integer capturarOpcaoMenu() {
        System.out.print("Escolha uma opção: ");
        
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            return -1;
        }
        
        Integer opcao = scanner.nextInt();
        scanner.nextLine();
        return opcao;
    }

    public BigDecimal capturarValor(String prompt) {
        System.out.print(prompt);
        
        if (!scanner.hasNextBigDecimal()) {
            scanner.nextLine();
            return null;
        }
        
        BigDecimal valor = scanner.nextBigDecimal();
        scanner.nextLine();
        return valor;
    }

    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void exibirMensagem(String formato, Object... args) {
        System.out.printf(formato, args);
    }

    public void fechar() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
