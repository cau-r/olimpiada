package br.com.ucsal.olimpiadas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

	static long proximoParticipanteId = 1;
	static long proximaProvaId = 1;
	static long proximaQuestaoId = 1;
	static long proximaTentativaId = 1;

	static final List<Participante> participantes = new ArrayList<>();
	static final List<Prova> provas = new ArrayList<>();
	static final List<Questao> questoes = new ArrayList<>();
	static final List<Tentativa> tentativas = new ArrayList<>();

	public static void main(String[] args) {
		Seed.seed();

		while (true) {
			Menu.exibirMenu();

			switch (EntradaUtil.lerLinha()) {
				case "1" -> new CadastroParticipante().cadastrar();
				case "2" -> new CadastroProva().cadastrar();
				case "3" -> new CadastroQuestao().cadastrar();
				case "4" -> AplicacaoProva.aplicarProva();
				case "5" -> ListarTentativas.listarTentativas();
				case "0" -> {
					System.out.println("tchau");
					return;
				}
				default -> System.out.println("opção inválida");
			}
		}
	}
	
}