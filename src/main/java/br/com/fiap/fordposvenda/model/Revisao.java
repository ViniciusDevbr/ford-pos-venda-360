package br.com.fiap.fordposvenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Revisao {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne private Veiculo veiculo;
    @ManyToOne private Concessionaria concessionaria;
    @PastOrPresent private LocalDate dataRevisao;
    @PositiveOrZero private Integer quilometragem;
    private String tipoRevisao;
    private String descricaoServico;
    @PositiveOrZero private BigDecimal valorServico;
    private Integer proximaRevisaoKm;
    @FutureOrPresent private LocalDate proximaRevisaoData;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Veiculo getVeiculo(){return veiculo;} public void setVeiculo(Veiculo veiculo){this.veiculo=veiculo;}
    public Concessionaria getConcessionaria(){return concessionaria;} public void setConcessionaria(Concessionaria concessionaria){this.concessionaria=concessionaria;}
    public LocalDate getDataRevisao(){return dataRevisao;} public void setDataRevisao(LocalDate dataRevisao){this.dataRevisao=dataRevisao;}
    public Integer getQuilometragem(){return quilometragem;} public void setQuilometragem(Integer quilometragem){this.quilometragem=quilometragem;}
    public String getTipoRevisao(){return tipoRevisao;} public void setTipoRevisao(String tipoRevisao){this.tipoRevisao=tipoRevisao;}
    public String getDescricaoServico(){return descricaoServico;} public void setDescricaoServico(String descricaoServico){this.descricaoServico=descricaoServico;}
    public BigDecimal getValorServico(){return valorServico;} public void setValorServico(BigDecimal valorServico){this.valorServico=valorServico;}
    public Integer getProximaRevisaoKm(){return proximaRevisaoKm;} public void setProximaRevisaoKm(Integer proximaRevisaoKm){this.proximaRevisaoKm=proximaRevisaoKm;}
    public LocalDate getProximaRevisaoData(){return proximaRevisaoData;} public void setProximaRevisaoData(LocalDate proximaRevisaoData){this.proximaRevisaoData=proximaRevisaoData;}
}
