package br.com.ucsal.olimpiadas;

import java.util.ArrayList;
import java.util.List;

public class Tentativa {
	private long id;
	private long participanteId;
	private long provaId;

	public Tentativa(Long participanteId, Long provaId){
		this.participanteId = participanteId;
		this.provaId = provaId;

	}


	private final List<Resposta> respostas = new ArrayList<>();

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getParticipanteId() {
		return participanteId;
	}

	public void setParticipanteId(long participanteId) {
		this.participanteId = participanteId;
	}

	public long getProvaId() {
		return provaId;
	}

	public void setProvaId(long provaId) {
		this.provaId = provaId;
	}

	public List<Resposta> getRespostas() {
		return respostas;
	}

	public void adicionarResposta(Resposta resposta) {
    this.respostas.add(resposta);
}

}
