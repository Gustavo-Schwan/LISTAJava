package com.trabalho.model;

import java.time.LocalDate;

public class Pessoa {

        private int id;
        private String nome;
        private String sobrenome;
        private LocalDate dataNascimento;
        private String cpf;

        private int endereco;

        private LocalDate dataNascimentoInicio;

    public Pessoa(int id, String nome, LocalDate dataNascimento, String sobrenome, String cpf, int endereco) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
        this.endereco = endereco;
    }

    public Pessoa(String nome, String sobrenome, LocalDate dataNascimento, String cpf, int endereco) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.endereco = endereco;
    }

    public Pessoa() {
    }

    public int getId() {
        return id;
    }
    public void setId(int id) { this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getEndereco() {
        return endereco;
    }

    public void setEndereco(int endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", sobrenome='" + sobrenome + '\'' +
                ", dataNascimento=" + dataNascimento +
                ", cpf='" + cpf + '\'' +
                ", endereco=" + endereco +
                '}';
    }


    public LocalDate getDataNascimentoInicio() {
        return dataNascimentoInicio;
    }

    public void setDataNascimentoInicio(LocalDate dataNascimentoInicio) {
        this.dataNascimentoInicio = dataNascimentoInicio;
    }

}

