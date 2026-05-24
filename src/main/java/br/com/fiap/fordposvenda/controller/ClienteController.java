package br.com.fiap.fordposvenda.controller;

import br.com.fiap.fordposvenda.dto.*;
import br.com.fiap.fordposvenda.model.Cliente;
import br.com.fiap.fordposvenda.service.ClienteService;
import br.com.fiap.fordposvenda.service.CrudService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Gestão de clientes Ford e fidelização")
public class ClienteController extends CrudController<Cliente> {
    private final ClienteService service;
    public ClienteController(ClienteService service) { this.service = service; }
    protected CrudService<Cliente> service() { return service; }
    protected String basePath() { return "/api/clientes"; }

    @GetMapping("/risco-abandono")
    @Operation(summary = "Lista clientes em risco de abandono")
    public List<Cliente> riscoAbandono() { return service.clientesRiscoAbandono(); }

    @GetMapping("/{id}/historico")
    @Operation(summary = "Retorna histórico completo do cliente")
    public HistoricoClienteResponse historico(@PathVariable Long id) { return service.historico(id); }

    @PostMapping("/{id}/adicionar-pontos")
    @Operation(summary = "Adiciona pontos de fidelidade ao cliente")
    public Cliente adicionarPontos(@PathVariable Long id, @Valid @RequestBody PontosRequest request) { return service.adicionarPontos(id, request.pontos()); }
}
