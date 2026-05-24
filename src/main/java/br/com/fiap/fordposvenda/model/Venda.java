package br.com.fiap.fordposvenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Venda {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne private Cliente cliente;
    @OneToOne private Veiculo veiculo;
    @ManyToOne private Concessionaria concessionaria;
    @PastOrPresent private LocalDate dataVenda = LocalDate.now();
    @Positive private BigDecimal valorVenda;
    private String formaPagamento;
    private String observacoes;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Cliente getCliente(){return cliente;} public void setCliente(Cliente cliente){this.cliente=cliente;}
    public Veiculo getVeiculo(){return veiculo;} public void setVeiculo(Veiculo veiculo){this.veiculo=veiculo;}
    public Concessionaria getConcessionaria(){return concessionaria;} public void setConcessionaria(Concessionaria concessionaria){this.concessionaria=concessionaria;}
    public LocalDate getDataVenda(){return dataVenda;} public void setDataVenda(LocalDate dataVenda){this.dataVenda=dataVenda;}
    public BigDecimal getValorVenda(){return valorVenda;} public void setValorVenda(BigDecimal valorVenda){this.valorVenda=valorVenda;}
    public String getFormaPagamento(){return formaPagamento;} public void setFormaPagamento(String formaPagamento){this.formaPagamento=formaPagamento;}
    public String getObservacoes(){return observacoes;} public void setObservacoes(String observacoes){this.observacoes=observacoes;}
}
