package org.example.model;

import javax.persistence.*;
import java.time.LocalDate;
import java.io.Serializable;
@Entity
@Table(name = "Reservas")
public class Reserva{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    private String Status;
    private LocalDate DataReserva;
    @ManyToOne
    @JoinColumn(name = "Usuario-id")
    private Usuario Usuarios;
    @ManyToOne
    @JoinColumn(name = "Livro-id")
    private Livro Livros;

    public Reserva() {}
    public Reserva(int id, String status, LocalDate dataReserva, Usuario usuarios, Livro livros) {
        Id = id;
        Status = status;
        DataReserva = dataReserva;
        Usuarios = usuarios;
        Livros = livros;
    }
    public Reserva(Usuario usuario, Livro livro){
        this.Usuarios = usuario;
        this.Livros= livro;
        this.DataReserva = LocalDate.now();
        this.Status = "Pendente";
    }

    public void confirmarReserva(){
        this.Status = "Confirmada";
        System.out.println("Reserva: "+Id+" confirmada com socesso!");
    }

    public int getId() {return Id;}
    public void setId(int id) {Id = id;}

    public String getStatus() {return Status;}
    public void setStatus(String status) {Status = status;}

    public LocalDate getDataReserva() {return DataReserva;}
    public void setDataReserva(LocalDate dataReserva) {DataReserva = dataReserva;}

    public Usuario getUsuarios() {return Usuarios;}
    public void setUsuarios(Usuario usuarios) {Usuarios = usuarios;}

    public Livro getLivros() {return Livros;}
    public void setLivros(Livro livros) {Livros = livros;}

    @Override
    public String toString() {
        return "Reserva{" +
                "Id=" + Id +
                ", Status='" + Status + '\'' +
                ", DataReserva=" + DataReserva +
                ", Usuarios=" + Usuarios +
                ", Livros=" + Livros +
                '}';
    }
}