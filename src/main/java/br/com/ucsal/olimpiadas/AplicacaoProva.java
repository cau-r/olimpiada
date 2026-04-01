package br.com.ucsal.olimpiadas;


public class AplicacaoProva{

    private AplicacaoProva() {}

    public static void aplicarProva() {
        if (App.participantes.isEmpty()) {
            System.out.println("cadastre participantes primeiro");
            return;
        }
        if (App.provas.isEmpty()) {
            System.out.println("cadastre provas primeiro");
            return;
        }

        var participanteId = CadastroParticipante.escolher();
        if (participanteId == null)
            return;

        var provaId = CadastroProva.escolher();
        if (provaId == null)
            return;

        var questoesDaProva = App.questoes.stream()
                .filter(q -> q.getProvaId() == provaId)
                .toList();

        if (questoesDaProva.isEmpty()) {
            System.out.println("esta prova não possui questões cadastradas");
            return;
        }

        var tentativa = new Tentativa(participanteId, provaId);
        tentativa.setId(App.proximaTentativaId++);

        System.out.println("\n--- Início da Prova ---");

        for (var q : questoesDaProva) {
            System.out.println("\nQuestão #" + q.getId());
            System.out.println(q.getEnunciado());

            if (q.getFenInicial() != null) {
                System.out.println("Posição inicial:");
                TabuleiroUtil.imprimir(q.getFenInicial());
            }

            for (var alt : q.getAlternativas()) {
                System.out.println(alt);
            }

            System.out.print("Sua resposta (A–E): ");
            char marcada;
            try {
                marcada = AlternativaUtil.normalizar(EntradaUtil.lerLinha().trim().charAt(0));
            } catch (Exception e) {
                System.out.println("resposta inválida (marcando como errada)");
                marcada = 'X';
            }

            var r = new Resposta(q.getId(), marcada, q.isRespostaCorreta(marcada));
            tentativa.adicionarResposta(r);
        }

        App.tentativas.add(tentativa);

        int nota = calcularNota(tentativa);
        System.out.println("\n--- Fim da Prova ---");
        System.out.println("Nota (acertos): " + nota + " / " + tentativa.getRespostas().size());
    }

    public static int calcularNota(Tentativa tentativa) {
        int acertos = 0;
        for (var r : tentativa.getRespostas()) {
            if (r.isCorreta())
                acertos++;
        }
        return acertos;
    }
}
