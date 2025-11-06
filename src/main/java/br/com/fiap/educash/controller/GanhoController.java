package br.com.fiap.educash.controller;

import br.com.fiap.educash.model.Ganho;
import br.com.fiap.educash.service.GanhoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ganhos")
public class GanhoController {

    @Autowired
    private GanhoService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ganho salvar(@RequestBody Ganho ganho) {
        return service.criar(ganho);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Ganho buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Ganho> listarTodos() {
        return service.listarTodos();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Ganho atualizar(@PathVariable Long id, @RequestBody Ganho ganho) {
        return service.atualizar(id, ganho);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
