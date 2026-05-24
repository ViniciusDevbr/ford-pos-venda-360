package br.com.fiap.fordposvenda.service;

import br.com.fiap.fordposvenda.dto.RankingConcessionariaResponse;
import br.com.fiap.fordposvenda.model.Concessionaria;
import br.com.fiap.fordposvenda.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;

@Service
public class ConcessionariaService extends CrudService<Concessionaria> {
    private final ConcessionariaRepository repository;
    private final RevisaoRepository revisaoRepository;
    private final AtendimentoRepository atendimentoRepository;
    public ConcessionariaService(ConcessionariaRepository repository, RevisaoRepository revisaoRepository, AtendimentoRepository atendimentoRepository) {
        this.repository = repository; this.revisaoRepository = revisaoRepository; this.atendimentoRepository = atendimentoRepository;
    }
    protected JpaRepository<Concessionaria, Long> repository() { return repository; }
    protected String entityName() { return "Concessionaria"; }

    public List<RankingConcessionariaResponse> rankingPosVenda() {
        return repository.findAll().stream().map(c -> {
            long revisoes = revisaoRepository.findAll().stream().filter(r -> r.getConcessionaria()!=null && r.getConcessionaria().getId().equals(c.getId())).count();
            long atendimentos = atendimentoRepository.findAll().stream().filter(a -> a.getConcessionaria()!=null && a.getConcessionaria().getId().equals(c.getId())).count();
            return new RankingConcessionariaResponse(c.getId(), c.getNome(), revisoes, atendimentos, revisoes * 10 + atendimentos * 5);
        }).sorted(Comparator.comparingLong(RankingConcessionariaResponse::pontuacao).reversed()).toList();
    }
}
