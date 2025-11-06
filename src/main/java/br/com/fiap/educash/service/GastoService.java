package br.com.fiap.educash.service;

import br.com.fiap.educash.model.Gasto;
import br.com.fiap.educash.repository.GastoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GastoService {

    @Autowired
    private GastoRepository repository;

    public GastoService(GastoRepository repository) {
        this.repository = repository;
    }

    public List<Gasto> listarTodos() {
        return repository.findAll();
    }

    public Gasto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gasto não encontrado!"));
    }

    public Gasto criar(Gasto gasto) {
        return repository.save(gasto);
    }

    public Gasto atualizar(Long id, Gasto gasto) {
        if (repository.existsById(id)) {
            return repository.save(gasto);
        } else {
            throw new RuntimeException("Gasto não encontrado!");
        }
    }

    public void deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Gasto não encontrado!");
        }
    }
}
