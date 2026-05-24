package br.com.fiap.fordposvenda.exception;

import java.time.LocalDateTime;

public record ErrorResponse(LocalDateTime timestamp, int status, String erro, String mensagem, String path) {}
