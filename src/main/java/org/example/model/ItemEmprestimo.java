package org.example.model;

import javax.persistence.*;
import java.io.Serializable;
@Entity
@Table(name = "ItensEmprestados")
public class ItemEmprestimo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private int Quantidade;
    @ManyToOne
    @JoinColumn(name = "Livro-id")
    private Livro Livros;

    public ItemEmprestimo() {}

    public ItemEmprestimo(Long id, int quantidade, Livro livros) {
        Id = id;
        Quantidade = quantidade;
        Livros = livros;
    }

    public Long getId() {return Id;}
    public void setId(Long id) {Id = id;}

    public int getQuantidade() {return Quantidade;}
    public void setQuantidade(int quantidade) {Quantidade = quantidade;}

    public Livro getLivros() {return Livros;}
    public void setLivros(Livro livros) {Livros = livros;}

    @Override
    public String toString() {
        return "ItemEmprestimo{" +
                "Id=" + Id +
                ", Quantidade=" + Quantidade +
                ", Livros=" + Livros +
                '}';
    }
}