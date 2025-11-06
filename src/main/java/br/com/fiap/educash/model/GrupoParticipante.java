package br.com.fiap.educash.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "T_EDU_GRUPO_PARTICIPANTE")
public class GrupoParticipante implements Serializable {

    @EmbeddedId
    private GrupoParticipanteId id;


    public GrupoParticipante() {}

    public GrupoParticipante(Long idGrupo, Long idUsuario) {
        this.id = new GrupoParticipanteId(idGrupo, idUsuario);
    }

    public GrupoParticipanteId getId() {
        return id;
    }

    public void setId(GrupoParticipanteId id) {
        this.id = id;
    }

    public Long getIdGrupo() {
        return id != null ? id.getIdGrupo() : null;
    }

    public Long getIdUsuario() {
        return id != null ? id.getIdUsuario() : null;
    }
}
