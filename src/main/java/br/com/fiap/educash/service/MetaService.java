package br.com.fiap.educash.service;

import br.com.fiap.educash.model.Meta;
import br.com.fiap.educash.repository.MetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MetaService {

    @Autowired
    private MetaRepository repository;

    public MetaService(MetaRepository repository) {
        this.repository = repository;
    }

    public List<Meta> listarTodos() {
        return repository.findAll();
    }

    public Meta buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meta não encontrada!"));
    }

    public Meta criar(Meta meta) {
        return repository.save(meta);
    }

    public Meta atualizar(Long id, Meta meta) {
        if (repository.existsById(id)) {
            return repository.save(meta);
        } else {
            throw new RuntimeException("Meta não encontrada!");
        }
    }

    public void deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Meta não encontrada!");
        }
    }
}
