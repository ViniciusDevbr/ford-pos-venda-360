package br.com.fiap.fordposvenda.controller;

import br.com.fiap.fordposvenda.model.Venda;
import br.com.fiap.fordposvenda.service.VendaService;
import br.com.fiap.fordposvenda.service.CrudService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendas")
@Tag(name = "Vendas", description = "CRUD de Vendas")
public class VendaController extends CrudController<Venda> {
    private final VendaService service;
    public VendaController(VendaService service) { this.service = service; }
    protected CrudService<Venda> service() { return service; }
    protected String basePath() { return "/api/vendas"; }
}
