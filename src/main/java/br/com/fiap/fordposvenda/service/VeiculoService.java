package br.com.fiap.fordposvenda.service;

import br.com.fiap.fordposvenda.model.Veiculo;
import br.com.fiap.fordposvenda.repository.RevisaoRepository;
import br.com.fiap.fordposvenda.repository.VeiculoRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class VeiculoService extends CrudService<Veiculo> {
    private final VeiculoRepository repository;
    private final RevisaoRepository revisaoRepository;
    public VeiculoService(VeiculoRepository repository, RevisaoRepository revisaoRepository) { this.repository = repository; this.revisaoRepository = revisaoRepository; }
    protected JpaRepository<Veiculo, Long> repository() { return repository; }
    protected String entityName() { return "Veiculo"; }

    public List<Veiculo> revisaoProxima() {
        LocalDate dataLimite = LocalDate.now().plusDays(30);
        return repository.findAll().stream().filter(v -> revisaoRepository.findAll().stream().anyMatch(r ->
            r.getVeiculo()!=null && r.getVeiculo().getId().equals(v.getId()) &&
            ((r.getProximaRevisaoData()!=null && !r.getProximaRevisaoData().isAfter(dataLimite)) ||
             (r.getProximaRevisaoKm()!=null && v.getQuilometragemAtual()!=null && r.getProximaRevisaoKm() - v.getQuilometragemAtual() <= 1000))
        )).toList();
    }
}
