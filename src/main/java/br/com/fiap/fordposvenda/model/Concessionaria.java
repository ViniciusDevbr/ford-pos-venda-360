package br.com.fiap.fordposvenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Concessionaria {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String nome;
    @NotBlank @Column(unique = true) private String cnpj;
    @NotBlank private String cidade;
    @NotBlank private String estado;
    private String endereco;
    private String telefone;
    @Email private String email;
    private String status = "ATIVA";
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getCnpj(){return cnpj;} public void setCnpj(String cnpj){this.cnpj=cnpj;}
    public String getCidade(){return cidade;} public void setCidade(String cidade){this.cidade=cidade;}
    public String getEstado(){return estado;} public void setEstado(String estado){this.estado=estado;}
    public String getEndereco(){return endereco;} public void setEndereco(String endereco){this.endereco=endereco;}
    public String getTelefone(){return telefone;} public void setTelefone(String telefone){this.telefone=telefone;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
}
