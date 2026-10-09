package br.com.p2conecta.controller;


import br.com.p2conecta.dto.request.EmpreendedorRequest;
import br.com.p2conecta.dto.response.EmpreendedorResponse;
import br.com.p2conecta.service.EmpreendedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/empreendedores")
@RequiredArgsConstructor
public class EmpreendedorController {

    private final EmpreendedorService empreendedorService;

    // Cadastrar
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmpreendedorResponse cadastrar(
            @Valid @RequestBody EmpreendedorRequest request) {
        return empreendedorService.cadastrar(request);
    }

    // Listar todos
    @GetMapping
    public List<EmpreendedorResponse> listarTodos() {
        return empreendedorService.listarTodos();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public EmpreendedorResponse buscarPorId(
            @PathVariable Long id) {
        return empreendedorService.buscarPorId(id);
    }

    // Editar
    @PutMapping("/{id}")
    public EmpreendedorResponse editar(
            @PathVariable Long id,
            @Valid @RequestBody EmpreendedorRequest request) {
        return empreendedorService.editar(id, request);
    }

    // Deletar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        empreendedorService.deletar(id);
    }
}

