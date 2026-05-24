package br.com.fiap.fordposvenda.dto;

import br.com.fiap.fordposvenda.model.*;
import java.util.List;

public record HistoricoClienteResponse(Cliente cliente, List<Veiculo> veiculos, List<Venda> vendas, List<Revisao> revisoes, List<Atendimento> atendimentos, Integer pontosFidelidade, String statusFidelidade) {}
