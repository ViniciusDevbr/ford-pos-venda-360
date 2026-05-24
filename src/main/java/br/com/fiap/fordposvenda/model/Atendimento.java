package br.com.fiap.fordposvenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
public class Atendimento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne private Cliente cliente;
    @ManyToOne private Funcionario funcionario;
    @ManyToOne private Concessionaria concessionaria;
    @NotBlank private String tipoAtendimento;
    private String descricao;
    @PastOrPresent private LocalDateTime dataAtendimento = LocalDateTime.now();
    private String status = "ABERTO";
    private String canalAtendimento;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Cliente getCliente(){return cliente;} public void setCliente(Cliente cliente){this.cliente=cliente;}
    public Funcionario getFuncionario(){return funcionario;} public void setFuncionario(Funcionario funcionario){this.funcionario=funcionario;}
    public Concessionaria getConcessionaria(){return concessionaria;} public void setConcessionaria(Concessionaria concessionaria){this.concessionaria=concessionaria;}
    public String getTipoAtendimento(){return tipoAtendimento;} public void setTipoAtendimento(String tipoAtendimento){this.tipoAtendimento=tipoAtendimento;}
    public String getDescricao(){return descricao;} public void setDescricao(String descricao){this.descricao=descricao;}
    public LocalDateTime getDataAtendimento(){return dataAtendimento;} public void setDataAtendimento(LocalDateTime dataAtendimento){this.dataAtendimento=dataAtendimento;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
    public String getCanalAtendimento(){return canalAtendimento;} public void setCanalAtendimento(String canalAtendimento){this.canalAtendimento=canalAtendimento;}
}
