package org.example.model;

import javax.persistence.*;
import java.io.Serializable;
@Entity
@Table(name = "Usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String Nome;
    private String Matricula;
    private String CPF;

    public Usuario() {}
    public Usuario(Long id, String nome, String matricula, String CPF) {
        Id = id;
        Nome = nome;
        Matricula = matricula;
        this.CPF = CPF;
    }

    public Long getId() {return Id;}
    public void setId(Long id) {Id = id;}

    public String getNome() {return Nome;}
    public void setNome(String nome) {Nome = nome;}

    public String getMatricula() {return Matricula;}
    public void setMatricula(String matricula) {Matricula = matricula;}

    public String getCPF() {return CPF;}
    public void setCPF(String CPF) {this.CPF = CPF;}

    @Override
    public String toString() {
        return "Usuario{" +
                "Id=" + Id +
                ", Nome='" + Nome + '\'' +
                ", Matricula='" + Matricula + '\'' +
                ", CPF='" + CPF + '\'' +
                '}';
    }
}
