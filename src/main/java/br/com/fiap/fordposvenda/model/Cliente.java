package br.com.fiap.fordposvenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class Cliente {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String nome;
    @NotBlank @Column(unique = true) private String cpf;
    @Email @NotBlank private String email;
    @NotBlank private String telefone;
    private String endereco;
    private LocalDate dataCadastro = LocalDate.now();
    private String statusFidelidade = "Bronze";
    private Integer pontosFidelidade = 0;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getCpf(){return cpf;} public void setCpf(String cpf){this.cpf=cpf;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getTelefone(){return telefone;} public void setTelefone(String telefone){this.telefone=telefone;}
    public String getEndereco(){return endereco;} public void setEndereco(String endereco){this.endereco=endereco;}
    public LocalDate getDataCadastro(){return dataCadastro;} public void setDataCadastro(LocalDate dataCadastro){this.dataCadastro=dataCadastro;}
    public String getStatusFidelidade(){return statusFidelidade;} public void setStatusFidelidade(String statusFidelidade){this.statusFidelidade=statusFidelidade;}
    public Integer getPontosFidelidade(){return pontosFidelidade;} public void setPontosFidelidade(Integer pontosFidelidade){this.pontosFidelidade=pontosFidelidade;}
}
