package br.com.fiap.educash.controller;

import br.com.fiap.educash.model.Gasto;
import br.com.fiap.educash.service.GastoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gastos")
public class GastoController {

    @Autowired
    private GastoService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Gasto salvar(@RequestBody Gasto gasto) {
        return service.criar(gasto);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Gasto buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Gasto> listarTodos() {
        return service.listarTodos();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Gasto atualizar(@PathVariable Long id, @RequestBody Gasto gasto) {
        return service.atualizar(id, gasto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
