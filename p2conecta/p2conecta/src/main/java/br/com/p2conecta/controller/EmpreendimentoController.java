package br.com.p2conecta.controller;

import br.com.p2conecta.dto.request.EmpreendimentoRequest;
import br.com.p2conecta.dto.response.EmpreendimentoResponse;
import br.com.p2conecta.service.EmpreendimentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api-empreendimentos")
@RequiredArgsConstructor
public class EmpreendimentoController {


    private final EmpreendimentoService empreendimentoService;

    // Cadastrar
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmpreendimentoResponse cadastrar(
            @Valid @RequestBody EmpreendimentoRequest request) {
        return empreendimentoService.cadastrar(request);
    }

    // Listar todos
    @GetMapping
    public List<EmpreendimentoResponse> listarTodos() {
        return empreendimentoService.listarTodos();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public EmpreendimentoResponse buscarPorId(
            @PathVariable Long id) {
        return empreendimentoService.buscarPorId(id);
    }

    // Editar
    @PutMapping("/{id}")
    public EmpreendimentoResponse editar(
            @PathVariable Long id,
            @Valid @RequestBody EmpreendimentoRequest request) {
        return empreendimentoService.editar(id, request);
    }

    // Deletar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        empreendimentoService.deletar(id);
    }
}
