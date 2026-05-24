package br.com.fiap.fordposvenda.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record PontosRequest(@Positive Integer pontos, @NotBlank String motivo) {}
