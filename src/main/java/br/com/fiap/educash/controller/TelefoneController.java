package br.com.fiap.educash.controller;

import br.com.fiap.educash.model.Telefone;
import br.com.fiap.educash.service.TelefoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/telefones")
public class TelefoneController {

    @Autowired
    private TelefoneService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Telefone salvar(@RequestBody Telefone telefone) {
        return service.criar(telefone);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Telefone buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Telefone> listarTodos() {
        return service.listarTodos();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Telefone atualizar(@PathVariable Long id, @RequestBody Telefone telefone) {
        return service.atualizar(id, telefone);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
