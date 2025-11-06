package br.com.fiap.educash.model;

import jakarta.persistence.*;

@Entity
@Table(name = "T_EDU_GASTO")
@SequenceGenerator(
        name = "gasto_seq",
        sequenceName = "SEQ_T_EDU_GASTO",
        allocationSize = 1
)
public class Gasto {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gasto_seq")
    @Column(name = "ID_GASTO", nullable = false)
    private Long id;

    @Column(name = "ID_USUARIO", nullable = false)
    private Long idUsuario;

    @Column(name = "GST_TIPO", nullable = false)
    private String tipo;

    @Column(name = "GST_VALOR", nullable = false)
    private Double valor;

    public Gasto(Long id, Long idUsuario, String tipo, Double valor) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.tipo = tipo;
        this.valor = valor;
    }

    public Gasto(Long idUsuario, String tipo, Double valor) {
        this.idUsuario = idUsuario;
        this.tipo = tipo;
        this.valor = valor;
    }

    public Gasto() {}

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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
