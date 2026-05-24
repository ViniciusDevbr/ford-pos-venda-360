package br.com.fiap.fordposvenda.controller;

import br.com.fiap.fordposvenda.dto.RankingConcessionariaResponse;
import br.com.fiap.fordposvenda.model.Concessionaria;
import br.com.fiap.fordposvenda.service.ConcessionariaService;
import br.com.fiap.fordposvenda.service.CrudService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/concessionarias")
@Tag(name = "Concessionárias", description = "Gestão de concessionárias e ranking de pós-venda")
public class ConcessionariaController extends CrudController<Concessionaria> {
    private final ConcessionariaService service;
    public ConcessionariaController(ConcessionariaService service) { this.service = service; }
    protected CrudService<Concessionaria> service() { return service; }
    protected String basePath() { return "/api/concessionarias"; }
    @GetMapping("/ranking-pos-venda")
    public List<RankingConcessionariaResponse> ranking() { return service.rankingPosVenda(); }
}
