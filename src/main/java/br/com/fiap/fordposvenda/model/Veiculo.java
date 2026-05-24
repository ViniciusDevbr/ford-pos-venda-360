package br.com.fiap.fordposvenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class Veiculo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String modelo;
    private String versao;
    @NotNull private Integer ano;
    private String cor;
    @NotBlank @Column(unique = true) private String placa;
    @NotBlank @Column(unique = true) private String chassi;
    @PositiveOrZero private Integer quilometragemAtual;
    private LocalDate dataCadastro = LocalDate.now();
    @ManyToOne @JoinColumn(name="cliente_id") private Cliente cliente;
    @ManyToOne @JoinColumn(name="concessionaria_id") private Concessionaria concessionariaOrigem;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getModelo(){return modelo;} public void setModelo(String modelo){this.modelo=modelo;}
    public String getVersao(){return versao;} public void setVersao(String versao){this.versao=versao;}
    public Integer getAno(){return ano;} public void setAno(Integer ano){this.ano=ano;}
    public String getCor(){return cor;} public void setCor(String cor){this.cor=cor;}
    public String getPlaca(){return placa;} public void setPlaca(String placa){this.placa=placa;}
    public String getChassi(){return chassi;} public void setChassi(String chassi){this.chassi=chassi;}
    public Integer getQuilometragemAtual(){return quilometragemAtual;} public void setQuilometragemAtual(Integer quilometragemAtual){this.quilometragemAtual=quilometragemAtual;}
    public LocalDate getDataCadastro(){return dataCadastro;} public void setDataCadastro(LocalDate dataCadastro){this.dataCadastro=dataCadastro;}
    public Cliente getCliente(){return cliente;} public void setCliente(Cliente cliente){this.cliente=cliente;}
    public Concessionaria getConcessionariaOrigem(){return concessionariaOrigem;} public void setConcessionariaOrigem(Concessionaria concessionariaOrigem){this.concessionariaOrigem=concessionariaOrigem;}
}
