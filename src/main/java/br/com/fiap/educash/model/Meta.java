package br.com.fiap.educash.model;

import jakarta.persistence.*;

@Entity
@Table(name = "T_EDU_META")
@SequenceGenerator(
        name = "meta_seq",               // nome lógico usado na anotação @GeneratedValue
        sequenceName = "SEQ_T_EDU_META",       // nome real da sequência no Oracle
        allocationSize = 1                  // importante no Oracle (geralmente 1)
)
public class Meta {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "meta_seq")
    @Column(name = "ID_META")
    private Long id;

    @Column(name = "ID_USUARIO")
    private Long idUsuario;

    @Column(name = "MT_TIPO")
    private String tipo;

    @Column(name = "MT_VALOR")
    private Double valor;

    @Column(name = "MT_TEMPO_MESES")
    private int tempoMeses;

    public Meta(Long id, Long idUsuario, String tipo, Double valor, int tempoMeses) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.tipo = tipo;
        this.valor = valor;
        this.tempoMeses = tempoMeses;
    }

    public Meta(Long idUsuario, String tipo, Double valor, int tempoMeses) {
        this.idUsuario = idUsuario;
        this.tipo = tipo;
        this.valor = valor;
        this.tempoMeses = tempoMeses;
    }

    public Meta() {}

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

    public int getTempoMeses() {
        return tempoMeses;
    }

    public void setTempoMeses(int tempoMeses) {
        this.tempoMeses = tempoMeses;
    }
}
