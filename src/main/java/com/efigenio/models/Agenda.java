package com.efigenio.models;


import com.efigenio.Main;

public class Agenda {
    private String descricao;
    private String tipo;

    public Agenda(String descricao, String tipo) {
        this.descricao = descricao;
        this.tipo = tipo;
    }


    public String toString() {
        return "Descrição: " + this.descricao + "\n" + "Tipo: " + this.tipo + " Contato: " ;
    }
}
