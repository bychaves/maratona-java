package com.bychaves.maratonajava.javacore.Bintroducaometodos.test;

import com.bychaves.maratonajava.javacore.Bintroducaometodos.dominio.Funcionario;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        funcionario.nome = "Hashirama";
        funcionario.idade = 30;
        funcionario.salarios = new double[] {1200, 987.32, 2000};

        funcionario.imprime();

    }
}
