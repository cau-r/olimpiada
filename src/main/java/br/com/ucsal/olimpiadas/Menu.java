package br.com.ucsal.olimpiadas;

public class Menu {

    private Menu() {}

    public static void exibirMenu() {
        System.out.println("\n=== OLIMPÍADA DE QUESTÕES (V1) ===");
        System.out.println("1) Cadastrar participante");
        System.out.println("2) Cadastrar prova");
        System.out.println("3) Cadastrar questão (A–E) em uma prova");
        System.out.println("4) Aplicar prova (selecionar participante + prova)");
        System.out.println("5) Listar tentativas (resumo)");
        System.out.println("0) Sair");
        System.out.print("> ");
    }

    public static String lerOpcao() {
        return EntradaUtil.lerLinha();
    }
}