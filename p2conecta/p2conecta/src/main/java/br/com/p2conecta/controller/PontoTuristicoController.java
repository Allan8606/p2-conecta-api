package br.com.p2conecta.controller;


import br.com.p2conecta.dto.request.PontoTuristicoRequest;
import br.com.p2conecta.dto.response.PontoTuristicoResponse;
import br.com.p2conecta.service.PontoTuristicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pontos-turisticos")
@RequiredArgsConstructor
public class PontoTuristicoController {

    private final PontoTuristicoService pontoTuristicoService;

    // Cadastrar
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PontoTuristicoResponse cadastrar(
            @Valid @RequestBody PontoTuristicoRequest request) {
        return pontoTuristicoService.cadastrar(request);
    }

    // Listar todos
    @GetMapping
    public List<PontoTuristicoResponse> listarTodos() {
        return pontoTuristicoService.listarTodos();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public PontoTuristicoResponse buscarPorId(
            @PathVariable Long id) {
        return pontoTuristicoService.buscarPorId(id);
    }

    // Editar
    @PutMapping("/{id}")
    public PontoTuristicoResponse editar(
            @PathVariable Long id,
            @Valid @RequestBody PontoTuristicoRequest request) {
        return pontoTuristicoService.editar(id, request);
    }

    // Deletar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        pontoTuristicoService.deletar(id);
    }

}
