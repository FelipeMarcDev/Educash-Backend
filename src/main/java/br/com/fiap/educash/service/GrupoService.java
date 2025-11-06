package br.com.fiap.educash.service;

import br.com.fiap.educash.model.Grupo;
import br.com.fiap.educash.repository.GrupoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GrupoService {

    @Autowired
    private GrupoRepository repository;

    public GrupoService(GrupoRepository repository) {
        this.repository = repository;
    }

    public List<Grupo> listarTodos() {
        return repository.findAll();
    }

    public Grupo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grupo não encontrado!"));
    }

    public Grupo criar(Grupo grupo) {
        return repository.save(grupo);
    }

    public Grupo atualizar(Long id, Grupo grupo) {
        if (repository.existsById(id)) {
            return repository.save(grupo);
        } else {
            throw new RuntimeException("Grupo não encontrado!");
        }
    }

    public void deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Grupo não encontrado!");
        }
    }
}
