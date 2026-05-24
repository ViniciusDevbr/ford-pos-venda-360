package br.com.fiap.fordposvenda.service;

import br.com.fiap.fordposvenda.dto.HistoricoClienteResponse;
import br.com.fiap.fordposvenda.model.*;
import br.com.fiap.fordposvenda.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ClienteService extends CrudService<Cliente> {
    private final ClienteRepository repository;
    private final VeiculoRepository veiculoRepository;
    private final VendaRepository vendaRepository;
    private final RevisaoRepository revisaoRepository;
    private final AtendimentoRepository atendimentoRepository;

    public ClienteService(ClienteRepository repository, VeiculoRepository veiculoRepository, VendaRepository vendaRepository, RevisaoRepository revisaoRepository, AtendimentoRepository atendimentoRepository) {
        this.repository = repository; this.veiculoRepository = veiculoRepository; this.vendaRepository = vendaRepository; this.revisaoRepository = revisaoRepository; this.atendimentoRepository = atendimentoRepository;
    }
    protected JpaRepository<Cliente, Long> repository() { return repository; }
    protected String entityName() { return "Cliente"; }

    public Cliente adicionarPontos(Long id, Integer pontos) {
        Cliente cliente = buscarPorId(id);
        cliente.setPontosFidelidade(cliente.getPontosFidelidade() + pontos);
        int total = cliente.getPontosFidelidade();
        cliente.setStatusFidelidade(total >= 2000 ? "Diamante" : total >= 1000 ? "Ouro" : total >= 500 ? "Prata" : "Bronze");
        return repository.save(cliente);
    }

    public List<Cliente> clientesRiscoAbandono() {
        LocalDate limiteRevisao = LocalDate.now().minusMonths(12);
        LocalDate limiteAtendimento = LocalDate.now().minusMonths(6);
        return repository.findAll().stream().filter(cliente -> {
            List<Veiculo> veiculos = veiculoRepository.findAll().stream().filter(v -> v.getCliente()!=null && v.getCliente().getId().equals(cliente.getId())).toList();
            boolean semRevisaoRecente = revisaoRepository.findAll().stream().noneMatch(r -> r.getVeiculo()!=null && veiculos.contains(r.getVeiculo()) && r.getDataRevisao()!=null && r.getDataRevisao().isAfter(limiteRevisao));
            boolean semAtendimentoRecente = atendimentoRepository.findAll().stream().noneMatch(a -> a.getCliente()!=null && a.getCliente().getId().equals(cliente.getId()) && a.getDataAtendimento()!=null && a.getDataAtendimento().toLocalDate().isAfter(limiteAtendimento));
            return semRevisaoRecente || semAtendimentoRecente;
        }).toList();
    }

    public HistoricoClienteResponse historico(Long id) {
        Cliente cliente = buscarPorId(id);
        List<Veiculo> veiculos = veiculoRepository.findAll().stream().filter(v -> v.getCliente()!=null && v.getCliente().getId().equals(id)).toList();
        List<Venda> vendas = vendaRepository.findAll().stream().filter(v -> v.getCliente()!=null && v.getCliente().getId().equals(id)).toList();
        List<Revisao> revisoes = revisaoRepository.findAll().stream().filter(r -> r.getVeiculo()!=null && veiculos.contains(r.getVeiculo())).toList();
        List<Atendimento> atendimentos = atendimentoRepository.findAll().stream().filter(a -> a.getCliente()!=null && a.getCliente().getId().equals(id)).toList();
        return new HistoricoClienteResponse(cliente, veiculos, vendas, revisoes, atendimentos, cliente.getPontosFidelidade(), cliente.getStatusFidelidade());
    }
}
