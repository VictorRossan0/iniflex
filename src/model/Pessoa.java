package model;

import java.time.LocalDate;

/**
 * Classe base para representar uma pessoa, contendo nome e data de nascimento.
 * Esta classe é estendida por Funcionario, que adiciona informações específicas de um funcionário.
 * A classe é imutável, ou seja, seus atributos são finais e não possuem setters, garantindo que
 * os dados de uma pessoa não possam ser alterados após a criação do objeto.
 * 
 * @author Victor Rossano
 * 
 */
public class Pessoa {

    private final String nome;
    private final LocalDate dataNascimento;

    public Pessoa(String nome, LocalDate dataNascimento) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
}