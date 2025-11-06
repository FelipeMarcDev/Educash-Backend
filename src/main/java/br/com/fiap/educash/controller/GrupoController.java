package br.com.fiap.educash.controller;

import br.com.fiap.educash.model.Grupo;
import br.com.fiap.educash.service.GrupoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grupos")
public class GrupoController {

    @Autowired
    private GrupoService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Grupo salvar(@RequestBody Grupo grupo) {
        return service.criar(grupo);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Grupo buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Grupo> listarTodos() {
        return service.listarTodos();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Grupo atualizar(@PathVariable Long id, @RequestBody Grupo grupo) {
        return service.atualizar(id, grupo);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
