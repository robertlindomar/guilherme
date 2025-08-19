package com.dsmtec.dsmtec.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "componentes")

public class Componente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "ha")
    private Integer ha;

    Componente() {
    }

    Componente(String nome, Integer ha) {
        this.nome = nome;
        this.ha = ha;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getHa() {
        return ha;
    }

    public void setHa(Integer ha) {
        this.ha = ha;
    }

}
