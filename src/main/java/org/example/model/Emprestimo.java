package org.example.model;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.io.Serializable;
import java.util.List;
@Entity
@Table(name =  "Emprestimos")
public class Emprestimo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private LocalDate DataRetirada;
    private LocalDate DataDevolucao;
    @ManyToOne
    @JoinColumn(name = "Usuario-id")
    private Usuario usuario;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Emprestimo-id")
    private List<ItemEmprestimo> itens = new ArrayList<>();

    public Emprestimo() {
    }

    public Emprestimo(Long id, LocalDate dataRetirada, LocalDate dataDevolucao, List<ItemEmprestimo> itens, Usuario usuario) {
        Id = id;
        DataRetirada = dataRetirada;
        DataDevolucao = dataDevolucao;
        this.itens = itens;
        this.usuario = usuario;
    }

    public void adicionarLivro(Livro livro, int quantidade){
        ItemEmprestimo item = new ItemEmprestimo(null,quantidade, livro);
        this.itens.add(item);
    }

    public void mostrarResumo(){
        System.out.println("\n=== Resumo do Emprestimo ===");
        System.out.println("Usuário:" + (usuario != null ? usuario.getNome(): "Não informado"));
        System.out.println("Data Retirada "+ DataRetirada);
        System.out.println("Itens Emprestados:");
        for(ItemEmprestimo item : itens){
            System.out.println("_" + item.getLivros().getTitulo() + "(Qtd: "+ item.getQuantidade()+")");
        }
    }

    public Long getId() {return Id;}
    public void setId(Long id) {Id = id;}

    public LocalDate getDataRetirada() {return DataRetirada;}
    public void setDataRetirada(LocalDate dataRetirada) {DataRetirada = dataRetirada;}

    public Usuario getUsuario() {return usuario;}
    public void setUsuario(Usuario usuario) {this.usuario = usuario;}

    public LocalDate getDataDevolucao() {return DataDevolucao;}
    public void setDataDevolucao(LocalDate dataDevolucao) {DataDevolucao = dataDevolucao;}

    public List<ItemEmprestimo> getItens() {return itens;}
    public void setItens(List<ItemEmprestimo> itens) {this.itens = itens;}

    @Override
    public String toString() {
        return "Emprestimo{" +
                "Id=" + Id +
                ", DataRetirada=" + DataRetirada +
                ", DataDevolucao=" + DataDevolucao +
                ", itens=" + itens +
                '}';
    }
}