package br.com.p2conecta.controller;


import br.com.p2conecta.dto.request.AdministradorRequest;
import br.com.p2conecta.dto.response.AdministradorResponse;
import br.com.p2conecta.service.AdministradorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administradores")
@RequiredArgsConstructor
public class AdministradorController {
    private final AdministradorService administradorService;

    //Cadastrar
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdministradorResponse cadastrar(@Valid @RequestBody AdministradorRequest request){
        return administradorService.cadastrar(request);
    }

    //Listar Todos
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<AdministradorResponse> listarTodos(){
        return administradorService.listarTodos();
    }


    //Buscar Por ID
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public AdministradorResponse buscarPorId(@PathVariable Long id){
        return administradorService.buscarPorId(id);
    }

    //Editar
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public AdministradorResponse editar(@PathVariable Long id, @Valid @RequestBody AdministradorRequest request){
        return administradorService.editar(id, request);
    }

    //Deletar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id){
        administradorService.deletar(id);
    }


}

