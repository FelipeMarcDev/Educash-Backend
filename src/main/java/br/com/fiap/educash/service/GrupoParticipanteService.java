package br.com.fiap.educash.service;

import br.com.fiap.educash.model.Gasto;
import br.com.fiap.educash.model.Grupo;
import br.com.fiap.educash.model.GrupoParticipante;
import br.com.fiap.educash.model.GrupoParticipanteId;
import br.com.fiap.educash.repository.GrupoParticipanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GrupoParticipanteService {

    @Autowired
    private GrupoParticipanteRepository repository;

    public GrupoParticipante criar(GrupoParticipante gp) {
        return repository.save(gp);
    }

    public GrupoParticipante atualizar(GrupoParticipanteId id, GrupoParticipante gp) {
        if (repository.existsById(id)) {
            return repository.save(gp);
        } else {
            throw new RuntimeException("Relação Grupo-Participante não encontrada!");
        }
    }
    public GrupoParticipante buscarPorId(Long idGrupo, Long idUsuario) {
        GrupoParticipanteId id = new GrupoParticipanteId(idGrupo, idUsuario);
        Optional<GrupoParticipante> grupoParticipante = repository.findById(id);

        if (grupoParticipante.isPresent()) {
            return grupoParticipante.get();
        } else {
            throw new RuntimeException("Participação de grupo não encontrada!");
        }
    }

    public List<GrupoParticipante> listarTodos() {
        return repository.findAll();
    }

    public void deletar(GrupoParticipanteId id) {
        Optional<GrupoParticipante> grupoParticipante = repository.findById(id);
        if (grupoParticipante.isPresent()) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Relação Grupo-Participante não encontrada!");
        }
    }
}
