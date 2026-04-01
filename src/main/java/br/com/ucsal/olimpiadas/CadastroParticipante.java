package br.com.ucsal.olimpiadas;

public class CadastroParticipante implements ICadastro {

    @Override
    public void cadastrar() {
        System.out.print("Nome: ");
		var nome = EntradaUtil.lerLinha();

		System.out.print("Email (opcional): ");
		var email = EntradaUtil.lerLinha();

		if (nome == null || nome.isBlank()) {
			System.out.println("nome inválido");
			return;
		}

		var p = new Participante(nome, email);
		p.setId(App.proximoParticipanteId++);
		

		App.participantes.add(p);
		System.out.println("Participante cadastrado: " + p.getId());
    }

    public static Long escolher() {
    System.out.println("\nParticipantes:");
    for (var p : App.participantes) {
        System.out.printf("  %d) %s%n", p.getId(), p.getNome());
    }
    System.out.print("Escolha o id do participante: ");

    try {
        long id = Long.parseLong(EntradaUtil.lerLinha());
        boolean existe = App.participantes.stream().anyMatch(p -> p.getId() == id);
        if (!existe) {
            System.out.println("id inválido");
            return null;
        }
        return id;
    } catch (Exception e) {
        System.out.println("entrada inválida");
        return null;
    }
}
}
