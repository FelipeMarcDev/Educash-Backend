package br.com.fiap.educash.model;

import jakarta.persistence.*;

@Entity
@Table(name = "T_EDU_TELEFONE")
@SequenceGenerator(
        name = "telefone_seq",               // nome lógico usado na anotação @GeneratedValue
        sequenceName = "SEQ_T_EDU_TELEFONE",       // nome real da sequência no Oracle
        allocationSize = 1                  // importante no Oracle (geralmente 1)
)
public class Telefone {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "telefone_seq")
    @Column(name = "ID_TELEFONE")
    private Long id;

    @Column(name = "ID_USUARIO")
    private Long idUsuario;

    @Column(name = "TEL_NUMERO")
    private String numero;

    @Column(name = "TEL_DDD")
    private String ddd;

    public Telefone(Long id, Long idUsuario, String numero, String ddd) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.numero = numero;
        this.ddd = ddd;
    }

    public Telefone(Long idUsuario, String numero, String ddd) {
        this.idUsuario = idUsuario;
        this.numero = numero;
        this.ddd = ddd;
    }

    public Telefone() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }
}
