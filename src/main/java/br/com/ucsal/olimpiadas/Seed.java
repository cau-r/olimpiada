package br.com.ucsal.olimpiadas;

public class Seed {

    private Seed() {}

    public static void seed() {
        var prova = new Prova("Olimpíada 2026 • Nível 1 • Prova A");
        prova.setId(App.proximaProvaId++);
        App.provas.add(prova);

        var enunciado = """
                Questão 1 — Mate em 1.
                É a vez das brancas.
                Encontre o lance que dá mate imediatamente.
                """;

        var alternativas = new String[] { "A) Qh7#", "B) Qf5#", "C) Qc8#", "D) Qh8#", "E) Qe6#" };

        var fenInicial = "6k1/5ppp/8/8/8/7Q/6PP/6K1 w - - 0 1";

        var q1 = new Questao(prova.getId(), enunciado, alternativas, 'C', fenInicial);
        q1.setId(App.proximaQuestaoId++);

        App.questoes.add(q1);
    }
}