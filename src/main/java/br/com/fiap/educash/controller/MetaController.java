package br.com.fiap.educash.controller;

import br.com.fiap.educash.model.Meta;
import br.com.fiap.educash.service.MetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/metas")
public class MetaController {

    @Autowired
    private MetaService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Meta salvar(@RequestBody Meta meta) {
        return service.criar(meta);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Meta buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Meta> listarTodos() {
        return service.listarTodos();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Meta atualizar(@PathVariable Long id, @RequestBody Meta meta) {
        return service.atualizar(id, meta);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
