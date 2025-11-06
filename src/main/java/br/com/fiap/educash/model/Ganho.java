package br.com.fiap.educash.model;


import jakarta.persistence.*;

@Entity
@Table(name = "T_EDU_GANHO")
@SequenceGenerator(
        name = "ganho_seq",
        sequenceName = "SEQ_T_EDU_GANHO",
        allocationSize = 1
)
public class Ganho {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ganho_seq")
    @Column(name = "ID_GANHO", nullable = false)
    private Long id;

    @Column(name = "ID_USUARIO", nullable = false)
    private Long idUsuario;

    @Column(name = "GNH_TIPO", nullable = false)
    private String tipo;

    @Column(name = "GNH_VALOR", nullable = false)
    private Double valor;

    public Ganho(Long id, Long idUsuario, String tipo, Double valor) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.tipo = tipo;
        this.valor = valor;
    }

    public Ganho(Long idUsuario, String tipo, Double valor) {
        this.idUsuario = idUsuario;
        this.tipo = tipo;
        this.valor = valor;
    }

    public Ganho() {}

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
