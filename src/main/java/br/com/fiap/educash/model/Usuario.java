package br.com.fiap.educash.model;

import jakarta.persistence.*;

@Entity
@Table(name = "T_EDU_USUARIO")
@SequenceGenerator(
        name = "usuario_seq",
        sequenceName = "seq_t_edu_usuario",
        allocationSize = 1
)
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "usuario_seq")
    @Column(name = "ID_USUARIO")
    private Long id;

    @Column(name = "ID_GRUPO")
    private Long idGrupo;

    @Column(name = "USU_NOME", nullable = false, length = 40)
    private String nome;

    @Column(name = "USU_EMAIL",  nullable = false, length = 80)
    private String email;

    @Column(name = "USU_SENHA", nullable = false, length = 20)
    private String senha;

    public Usuario(Long id, Long idGrupo, String nome, String email, String senha) {
        this.id = id;
        this.idGrupo = idGrupo;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }
    public Usuario( Long idGrupo, String nome, String email, String senha) {
        this.idGrupo = idGrupo;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public Usuario() {
    }

    public Usuario(String nome, String email, String senha) {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(Long idGrupo) {
        this.idGrupo = idGrupo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
