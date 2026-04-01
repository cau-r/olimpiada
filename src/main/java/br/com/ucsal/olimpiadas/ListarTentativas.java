package br.com.ucsal.olimpiadas;

public class ListarTentativas {

    static void listarTentativas() {
        System.out.println("\n--- Tentativas ---");
        for (var t : App.tentativas) {
            System.out.printf("#%d | participante=%d | prova=%d | nota=%d/%d%n",
                    t.getId(), t.getParticipanteId(), t.getProvaId(),
                    AplicacaoProva.calcularNota(t),
                    t.getRespostas().size());
        }
    }
}
