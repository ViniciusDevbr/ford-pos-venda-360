package br.com.fiap.fordposvenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class CampanhaFidelidade {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String titulo;
    private String descricao;
    @NotNull private LocalDate dataInicio;
    @NotNull private LocalDate dataFim;
    private String tipoCampanha;
    private String beneficio;
    @PositiveOrZero private Integer pontuacaoGerada;
    private String status = "ATIVA";
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitulo(){return titulo;} public void setTitulo(String titulo){this.titulo=titulo;}
    public String getDescricao(){return descricao;} public void setDescricao(String descricao){this.descricao=descricao;}
    public LocalDate getDataInicio(){return dataInicio;} public void setDataInicio(LocalDate dataInicio){this.dataInicio=dataInicio;}
    public LocalDate getDataFim(){return dataFim;} public void setDataFim(LocalDate dataFim){this.dataFim=dataFim;}
    public String getTipoCampanha(){return tipoCampanha;} public void setTipoCampanha(String tipoCampanha){this.tipoCampanha=tipoCampanha;}
    public String getBeneficio(){return beneficio;} public void setBeneficio(String beneficio){this.beneficio=beneficio;}
    public Integer getPontuacaoGerada(){return pontuacaoGerada;} public void setPontuacaoGerada(Integer pontuacaoGerada){this.pontuacaoGerada=pontuacaoGerada;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
}
