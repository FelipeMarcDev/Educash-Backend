package br.com.fiap.educash.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class GrupoParticipanteId implements Serializable {

    @Column(name = "ID_GRUPO", nullable = false)
    private Long idGrupo;

    @Column(name = "ID_USUARIO", nullable = false)
    private Long idUsuario;

    public GrupoParticipanteId() {}

    public GrupoParticipanteId(Long idGrupo, Long idUsuario) {
        this.idGrupo = idGrupo;
        this.idUsuario = idUsuario;
    }

    public Long getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(Long idGrupo) {
        this.idGrupo = idGrupo;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GrupoParticipanteId that = (GrupoParticipanteId) o;
        return Objects.equals(idGrupo, that.idGrupo) &&
                Objects.equals(idUsuario, that.idUsuario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idGrupo, idUsuario);
    }
}
