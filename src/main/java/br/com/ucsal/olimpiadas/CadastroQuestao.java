package br.com.ucsal.olimpiadas;

public class CadastroQuestao implements ICadastro {

    @Override
    public void cadastrar() {
        if (App.provas.isEmpty()) {
            System.out.println("não há provas cadastradas");
            return;
        }
        
        var provaId = CadastroProva.escolher();
        if (provaId == null)
            return;

        System.out.println("Enunciado:");
        var enunciado = EntradaUtil.lerLinha();

        var alternativas = new String[5];
        for (int i = 0; i < 5; i++) {
            char letra = (char) ('A' + i);
            System.out.print("Alternativa " + letra + ": ");
            alternativas[i] = letra + ") " + EntradaUtil.lerLinha();
        }

        System.out.print("Alternativa correta (A–E): ");
        char correta;
        try {
            correta = AlternativaUtil.normalizar(EntradaUtil.lerLinha().trim().charAt(0));
        } catch (Exception e) {
            System.out.println("alternativa inválida");
            return;
        }

        var q = new Questao(provaId, enunciado, alternativas, correta);
        q.setId(App.proximaQuestaoId++);

        App.questoes.add(q);
        System.out.println("Questão cadastrada: " + q.getId() + " (na prova " + provaId + ")");
    }
}

