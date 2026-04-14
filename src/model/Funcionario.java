package model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Classe que representa um funcionário, estendendo a classe base Pessoa.
 * Adiciona informações específicas de um funcionário, como salário e função.
 * A classe é mutável, permitindo alterações no salário através do setter.
 * 
 * @author Victor Rossano
 * 
 */
public class Funcionario extends Pessoa {

    private BigDecimal salario;
    private final String funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    @Override
    public String toString() {
        return getNome() + " | " + getDataNascimento() + " | " + salario + " | " + funcao;
    }
}