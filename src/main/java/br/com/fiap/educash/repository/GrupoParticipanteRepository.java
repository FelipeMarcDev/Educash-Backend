package br.com.fiap.educash.repository;

import br.com.fiap.educash.model.GrupoParticipante;
import br.com.fiap.educash.model.GrupoParticipanteId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrupoParticipanteRepository extends JpaRepository<GrupoParticipante, GrupoParticipanteId> {
}
