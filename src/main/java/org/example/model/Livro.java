package org.example.model;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "Livros")
public class Livro implements Buscavel, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String Titulo;
    private String Autor;
    private String Isbn;
    private int ExemplaresDisponiveis;

    public Livro(Long id, String titulo, String autor, String isbn, int exemplaresDisponiveis) {
        Id = id;
        Titulo = titulo;
        Autor = autor;
        Isbn = isbn;
        ExemplaresDisponiveis = exemplaresDisponiveis;
    }
    public Livro() {}

    public Long getId() {return Id;}
    public void setId(Long id) {Id = id;}

    public String getTitulo() {return Titulo;}
    public void setTitulo(String titulo) {Titulo = titulo;}

    public String getAutor() {return Autor;}
    public void setAutor(String autor) {Autor = autor;}

    public String getIsbn() {return Isbn;}
    public void setIsbn(String isbn) {Isbn = isbn;}

    public int getExemplaresDisponiveis() {return ExemplaresDisponiveis;}
    public void setExemplaresDisponiveis(int exemplaresDisponiveis) {ExemplaresDisponiveis = exemplaresDisponiveis;}

    @Override
    public String toString() {
        return "Livro{" +
                "Id=" + Id +
                ", Titulo='" + Titulo + '\'' +
                ", Autor='" + Autor + '\'' +
                ", Isbn='" + Isbn + '\'' +
                ", ExemplaresDisponiveis=" + ExemplaresDisponiveis +
                '}';
    }

    @Override
    public String obterIdentificador() {
        return "";
    }
}