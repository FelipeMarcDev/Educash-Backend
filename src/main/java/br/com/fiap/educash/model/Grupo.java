package br.com.fiap.educash.model;


import jakarta.persistence.*;

@Entity
@Table(name = "T_EDU_GRUPO")
@SequenceGenerator(
        name = "grupo_seq",
        sequenceName = "SEQ_T_EDU_GRUPO",
        allocationSize = 1
)
public class Grupo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "grupo_seq")
    @Column(name = "ID_GRUPO", nullable = false)
    private Long id;

    @Column(name = "ID_CRIADORGRUPO", nullable = false)
    private Long idCriadorGrupo;

    @Column(name = "GRP_NOME")
    private String nome;

    public Grupo(Long id, Long idCriadorGrupo, String nome) {
        this.id = id;
        this.idCriadorGrupo = idCriadorGrupo;
        this.nome = nome;
    }

    public Grupo(Long idCriadorGrupo, String nome) {
        this.idCriadorGrupo = idCriadorGrupo;
        this.nome = nome;
    }

    public Grupo() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdCriadorGrupo() {
        return idCriadorGrupo;
    }

    public void setIdCriadorGrupo(Long idCriadorGrupo) {
        this.idCriadorGrupo = idCriadorGrupo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
