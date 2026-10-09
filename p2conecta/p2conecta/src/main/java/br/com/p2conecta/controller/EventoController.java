package br.com.p2conecta.controller;

import br.com.p2conecta.dto.request.EventoRequest;
import br.com.p2conecta.dto.response.EventoResponse;
import br.com.p2conecta.service.EventoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@RequiredArgsConstructor
public class EventoController {
    private final EventoService eventoService;

    // Cadastrar
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventoResponse cadastrar(
            @Valid @RequestBody EventoRequest request) {
        return eventoService.cadastrar(request);
    }

    // Listar todos
    @GetMapping
    public List<EventoResponse> listarTodos() {
        return eventoService.listarTodos();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public EventoResponse buscarPorId(
            @PathVariable Long id) {
        return eventoService.buscarPorId(id);
    }

    // Editar
    @PutMapping("/{id}")
    public EventoResponse editar(
            @PathVariable Long id,
            @Valid @RequestBody EventoRequest request) {
        return eventoService.editar(id, request);
    }

    // Deletar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        eventoService.deletar(id);
    }
}
