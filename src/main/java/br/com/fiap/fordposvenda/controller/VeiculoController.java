package br.com.fiap.fordposvenda.controller;

import br.com.fiap.fordposvenda.model.Veiculo;
import br.com.fiap.fordposvenda.service.CrudService;
import br.com.fiap.fordposvenda.service.VeiculoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@Tag(name = "Veículos", description = "Gestão de veículos e revisões próximas")
public class VeiculoController extends CrudController<Veiculo> {
    private final VeiculoService service;
    public VeiculoController(VeiculoService service) { this.service = service; }
    protected CrudService<Veiculo> service() { return service; }
    protected String basePath() { return "/api/veiculos"; }
    @GetMapping("/revisao-proxima")
    public List<Veiculo> revisaoProxima() { return service.revisaoProxima(); }
}
