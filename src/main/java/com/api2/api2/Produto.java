package com.api2.api2;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nome;
    private  double preco;

    public Produto(){}

    //id
    public  Long getId(){return id;}
    public void setId (Long id){this.id=id;}

    //nome
    public String getNome(){return nome;}
    public void setNome(String nome){this.nome = nome;}

    //preço
    public double getPreco(){return preco;}
    public void setPreco(double preco){this.preco = preco;}

}
