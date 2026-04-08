package com.trabalho.sistema;

import com.trabalho.dao.EnderecoDAO;
import com.trabalho.dao.PessoaDAO;
import com.trabalho.model.Endereco;
import com.trabalho.model.Pessoa;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args){

        EnderecoDAO dao = new EnderecoDAO();
        PessoaDAO dao1 = new PessoaDAO();

         /* APÓS A PRIMEIRA INSERÇÃO DEVE SER COMENTADO OS CODIGOOS DE INSERT PARA TESTES ADICIONAIS UMA VEZ QUE AS CLAUSULAS UNIQUE PRESENTES
         NO BANCO DE DADOS IRÃO CONFLITAR POR POSSUIR DADOS IGUAIS


          */


        System.out.println(" ===== INSERIR ENDEREÇO ======");

        Endereco e1 = dao.inserirSeNaoExistir(new Endereco("Rua São Miguel do Iguaçu", 1891, "Itaipulândia", "Paraná", "Brasil"));

        Endereco e2 = dao.inserirSeNaoExistir(new Endereco("Rua das Flores", 450, "Cascavel", "Paraná", "Brasil"));

        Endereco e3 = dao.inserirSeNaoExistir(new Endereco("Avenida Brasil", 1200, "Foz do Iguaçu", "Paraná", "Brasil"));

        Endereco e4 = dao.inserirSeNaoExistir(new Endereco("Rua Paraná", 789, "Toledo", "Paraná", "Brasil"));

        Endereco e5 = dao.inserirSeNaoExistir(new Endereco("Rua das Palmeiras", 321, "Medianeira", "Paraná", "Brasil"));

        Endereco e6 = dao.inserirSeNaoExistir(new Endereco("Avenida Independência", 654, "Santa Terezinha de Itaipu", "Paraná", "Brasil"));

        Endereco e7 = dao.inserirSeNaoExistir(new Endereco("Avenida Independência", 655, "Santa Terezinha de Itaipu", "Paraná", "Brasil"));


        System.out.println(" ===== INSERIR PESSOA ======");

        Pessoa p1 = dao1.inserirSeValido(new Pessoa("Willian", "Fanck", LocalDate.of(1995,9,2),"123.456.789-00",1));

        Pessoa p2 = dao1.inserirSeValido(new Pessoa("Mariana", "Silva", LocalDate.of(2000,5,15),"987.654.321-00",2));

        Pessoa p3 = dao1.inserirSeValido(new Pessoa("Carlos", "Oliveira", LocalDate.of(1988,3,22),"111.222.333-44",3));

        Pessoa p4 = dao1.inserirSeValido(new Pessoa("Fernanda", "Souza", LocalDate.of(1992,7,30),"555.666.777-88",4));

        Pessoa p5 = dao1.inserirSeValido(new Pessoa("Lucas", "Pereira", LocalDate.of(1999,11,10),"999.888.777-66",5));

        Pessoa p6 = dao1.inserirSeValido(new Pessoa("Juliana", "Costa", LocalDate.of(1997,1,5),"444.555.666-77",6));



        System.out.println(" ===== ATUALIZAR  ENDEREÇO ======");

        /* Editar ENDEREÇO que da break no sistema pois o id do endereço não esta presente no banco de dados
         utilizei para teste de tratamento de erro
        Endereco e = new Endereco();
        e.setId(9);
        e.setCidade("Curitiba");
        e.setEstado("PR");
        dao.editarEndereco(e);
        boolean editado = dao.editarEndereco(e);
        if (editado == true ) {
            System.out.println("Endereço editado com sucesso? " + editado);
        }
         */

        Endereco e = new Endereco();
        e.setId(5);
        e.setCidade("Curitiba");
        e.setEstado("PR");
        dao.editarEndereco(e);
        boolean editado = dao.editarEndereco(e);
        if (editado == true ) {
            System.out.println("Atualizado com sucesso " + dao.buscarEnderecoPorID(e.getId()).orElse(null));
        }


        System.out.println(" ===== DELETAR ENDEREÇO ======");

        boolean deletado = dao.deletarEndereco(1);
        if (deletado == true ) {
            System.out.println("Endereço deletado com sucesso? " + deletado);
        }



        /* Editar pessoa que da break no sistema pois esta sem endereço,
         utilizei para teste de tratamento de erro conforme solicitado na OBS do trabalho



        Pessoa p = new Pessoa();
        p.setId(3);
        p.setCpf("103.813.999-71");
        p.setNome("Gustavo");
        dao1.editarPessoa(p);

         */


        /* Editar pessoa que da break no sistema pois o id da pessoa não esta presente no banco de dados
         utilizei para teste de tratamento de erro



        Pessoa p = new Pessoa();
        p.setId(7);
        p.setCpf("103.813.999-71");
        p.setEndereco(6);
        dao1.editarPessoa(p);

         */


        System.out.println(" ===== ATUALIZAR PESSOA ======");
        Pessoa p = new Pessoa();
        p.setId(5);
        p.setCpf("103.813.999-72");
        p.setEndereco(6);
        dao1.editarPessoa(p);
        boolean editada =dao1.editarPessoa(p);
        if (editada == true ) {
            System.out.println("Atualizado com sucesso " + dao1.buscarPessoaPorID(p.getId()).orElse(null));;
        }


        System.out.println(" ===== DELETAR PESSOA ======");

        boolean deletada = dao1.deletarPesssoa(3);
        if (deletada == true ) {
            System.out.println("Pessoa deletada com sucesso!" + deletada);
        }


        System.out.println(" ===== SELECIONAR TODOS OS ENDEREÇOS ======");


        List<Endereco> todos = dao.buscarTodosEndereços();
        todos.forEach(System.out::println);

        System.out.println(" ===== SELECIONAR TODAS AS PESSOAS ======");


        List<Pessoa> todas = dao1.buscarTodasPessoas();
        todas.forEach(System.out::println);

        System.out.println(" ===== BUSCAR ENDEREÇO POR ID ======");

        Optional<Endereco> encontrado = dao.buscarEnderecoPorID(4);
        encontrado.ifPresentOrElse(a -> System.out.println("Encontrado " + a),
                () -> System.out.println("Endereço não Encontrado "));

        System.out.println(" ===== BUSCAR PESSOA POR ID  ======");

        Optional<Pessoa> encontrada = dao1.buscarPessoaPorID(2);
        encontrada.ifPresentOrElse(a -> System.out.println("Encontrado " + a),
                () -> System.out.println("Pessoa não Encontrada "));

        System.out.println(" ===== BUSCAR PESSOA POR NOME ======");

        Optional<Pessoa> nomeEncontrado = dao1.buscarPessoaPorNome("Lucas");
        nomeEncontrado.ifPresentOrElse(a -> System.out.println("Encontrado " + a),
                () -> System.out.println("Pessoa não Encontrada "));



        System.out.println(" ===== BUSCAR PESSOA POR IDADE  ======");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = sc.nextInt();
        LocalDate hoje = LocalDate.now();
        LocalDate fim = hoje.minusYears(idade);
        LocalDate inicio = hoje.minusYears(idade + 1).plusDays(1);
        Pessoa p11 = new Pessoa();
        p11.setDataNascimento(fim);
        p11.setDataNascimentoInicio(inicio);

        Optional<Pessoa> anoEncontrada = dao1.buscarPessoaAno(p11);
        anoEncontrada.ifPresentOrElse(
                a -> System.out.println("Encontrado: " + a),
                () -> System.out.println("Pessoa não encontrada"));


        System.out.println(" ===== BUSCAR ENDEREÇO POR LOGRADOURO ======");

        Optional<Endereco> logradouroEncontrado = dao.buscarEnderecoPorLogradouro("Rua Paraná");
        logradouroEncontrado.ifPresentOrElse(a -> System.out.println("Encontrado " + a),
                () -> System.out.println("Endereço não Encontrado "));

        System.out.println(" ===== BUSCAR ENDEREÇO POR ESTADO ======");

        Optional<Endereco> estadoEncontrado = dao.buscarEnderecoPorEstado("PR");
        estadoEncontrado.ifPresentOrElse(a -> System.out.println("Encontrado " + a),
                () -> System.out.println("Endereço não Encontrado "));

        System.out.println(" ===== BUSCAR ENDEREÇO POR CIDADE ======");

        List<Endereco> cidadeEncontrado = dao.buscarEnderecoPorCidade("Santa Terezinha de Itaipu");
        if (cidadeEncontrado.isEmpty()){
            System.out.println("Endereço não Encontrado ");
        }
        else {
            cidadeEncontrado.forEach(a ->System.out.println("Encontrado " + a));
        }




    }

}
