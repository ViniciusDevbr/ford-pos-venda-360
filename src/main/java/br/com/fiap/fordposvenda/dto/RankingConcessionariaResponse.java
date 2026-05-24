package br.com.fiap.fordposvenda.dto;

public record RankingConcessionariaResponse(Long concessionariaId, String nome, long revisoes, long atendimentos, long pontuacao) {}
