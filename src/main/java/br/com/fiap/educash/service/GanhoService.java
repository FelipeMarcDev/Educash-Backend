package br.com.fiap.educash.service;

import br.com.fiap.educash.model.Ganho;
import br.com.fiap.educash.repository.GanhoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GanhoService {

    @Autowired
    private GanhoRepository repository;

    public GanhoService(GanhoRepository repository) {
        this.repository = repository;
    }

    public List<Ganho> listarTodos() {
        return repository.findAll();
    }

    public Ganho buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ganho não encontrado!"));
    }

    public Ganho criar(Ganho ganho) {
        return repository.save(ganho);
    }

    public Ganho atualizar(Long id, Ganho ganho) {
        if (repository.existsById(id)) {
            return repository.save(ganho);
        } else {
            throw new RuntimeException("Ganho não encontrado!");
        }
    }

    public void deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Ganho não encontrado!");
        }
    }
}
