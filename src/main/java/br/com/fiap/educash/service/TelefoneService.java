package br.com.fiap.educash.service;

import br.com.fiap.educash.model.Telefone;
import br.com.fiap.educash.repository.TelefoneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TelefoneService {

    @Autowired
    private TelefoneRepository repository;

    public TelefoneService(TelefoneRepository repository) {
        this.repository = repository;
    }

    public List<Telefone> listarTodos() {
        return repository.findAll();
    }

    public Telefone buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Telefone não encontrado!"));
    }

    public Telefone criar(Telefone telefone) {
        return repository.save(telefone);
    }

    public Telefone atualizar(Long id, Telefone telefone) {
        if (repository.existsById(id)) {
            return repository.save(telefone);
        } else {
            throw new RuntimeException("Telefone não encontrado!");
        }
    }

    public void deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Telefone não encontrado!");
        }
    }
}
