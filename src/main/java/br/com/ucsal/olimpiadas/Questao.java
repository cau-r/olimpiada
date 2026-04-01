package br.com.ucsal.olimpiadas;

import java.util.Arrays;

public class Questao {

	private long id;
	private long provaId;
	private String enunciado;
	private String[] alternativas = new String[5];
	private char alternativaCorreta;
	private String fenInicial;

	public Questao(long provaId, String enunciado, String[] alternativas, char alternativaCorreta) {
		this(provaId, enunciado, alternativas, alternativaCorreta, null);
	}

	public Questao(long provaId, String enunciado, String[] alternativas, char alternativaCorreta, String fenInicial) {
		this.provaId = provaId;
		this.enunciado = enunciado;
		setAlternativas(alternativas);
		this.alternativaCorreta = AlternativaUtil.normalizar(alternativaCorreta);
		this.fenInicial = fenInicial;
	}

	public String getFenInicial() {
		return fenInicial;
	}

	public void setFenInicial(String fenInicial) {
		this.fenInicial = fenInicial;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getProvaId() {
		return provaId;
	}

	public void setProvaId(long provaId) {
		this.provaId = provaId;
	}

	public String getEnunciado() {
		return enunciado;
	}

	public void setEnunciado(String enunciado) {
		this.enunciado = enunciado;
	}

	public String[] getAlternativas() {
		return alternativas;
	}

	public void setAlternativas(String[] alternativas) {
		if (alternativas == null || alternativas.length != 5) {
			throw new IllegalArgumentException("A questão deve possuir exatamente 5 alternativas.");
		}
		this.alternativas = Arrays.copyOf(alternativas, 5);
	}

	public char getAlternativaCorreta() {
		return alternativaCorreta;
	}

	public void setAlternativaCorreta(char alternativaCorreta) {
		this.alternativaCorreta = AlternativaUtil.normalizar(alternativaCorreta);
	}

	public boolean isRespostaCorreta(char marcada) {
		return AlternativaUtil.normalizar(marcada) == alternativaCorreta;
	}

}
