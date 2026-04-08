package com.trabalho.dao;

import com.trabalho.connection.ConnectionFactory;
import com.trabalho.model.Endereco;
import com.trabalho.model.Pessoa;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PessoaDAO {

    private static final String SQL_VERIFICAR_CPF =
            "SELECT id FROM pessoa WHERE cpf = ?";

    private static final String SQL_VERIFICAR_ENDERECO =
            "SELECT id FROM endereco WHERE id = ?";

    private static final String SQL_INSERIR =
            "INSERT INTO pessoa (nome, sobrenome, data_nascimento, cpf, endereco_id) VALUES ( ?, ?, ?, ?, ?)";


    public Pessoa inserirSeValido(Pessoa pessoa) {
        try (Connection conn = ConnectionFactory.getConnection()) {


            try (PreparedStatement stmtEndereco = conn.prepareStatement(SQL_VERIFICAR_ENDERECO)) {
                stmtEndereco.setInt(1, pessoa.getEndereco());
                try (ResultSet rsEndereco = stmtEndereco.executeQuery()) {
                    if (!rsEndereco.next()) {
                        System.out.println(" Pulou pessoa (Endereço " + pessoa.getEndereco() + " não existe): " +
                                pessoa.getNome() + " " + pessoa.getCpf());
                        return null;
                    }
                }
            }

            try (PreparedStatement stmtCpf = conn.prepareStatement(SQL_VERIFICAR_CPF)) {
                stmtCpf.setString(1, pessoa.getCpf());
                try (ResultSet rsCpf = stmtCpf.executeQuery()) {
                    if (rsCpf.next()) {

                        int idExistente = rsCpf.getInt("id");
                        pessoa.setId(idExistente);
                        System.out.println(" Pessoa já existe (CPF: " + pessoa.getCpf() + ") ID: " + idExistente);
                        return pessoa;
                    }
                }
            }

            try (PreparedStatement stmtInserir = conn.prepareStatement(SQL_INSERIR, Statement.RETURN_GENERATED_KEYS)) {
                stmtInserir.setString(1, pessoa.getNome());
                stmtInserir.setString(2, pessoa.getSobrenome());
                stmtInserir.setDate(3, Date.valueOf(pessoa.getDataNascimento()));
                stmtInserir.setString(4, pessoa.getCpf());
                stmtInserir.setInt(5, pessoa.getEndereco());

                int linhasAfetadas = stmtInserir.executeUpdate();
                if (linhasAfetadas > 0) {
                    try (ResultSet rs = stmtInserir.getGeneratedKeys()) {
                        if (rs.next()) {
                            pessoa.setId(rs.getInt(1));
                        }
                    }
                }
                System.out.println(" Pessoa inserida ID: " + pessoa.getId() +
                        " (CPF: " + pessoa.getCpf() + ", Endereço: " + pessoa.getEndereco() + ")");
                return pessoa;
            }

        } catch (SQLException e) {
            System.err.println(" Erro SQL ignorado para CPF " + pessoa.getCpf() + ": " + e.getMessage());
            return null;
        }
    }




        public boolean editarPessoa(Pessoa p) {

            StringBuilder sql = new StringBuilder("UPDATE pessoa SET ");
            List<Object> valores = new ArrayList<>();

            if (p.getNome() != null) {
                sql.append("nome = ?, ");
                valores.add(p.getNome());
            }

            if (p.getSobrenome() != null) {
                sql.append("sobrenome = ?, ");
                valores.add(p.getSobrenome());
            }

            if (p.getDataNascimento() != null) {
                sql.append("data_nascimento = ?, ");
                valores.add(p.getDataNascimento());
            }

            if (p.getCpf() != null) {
                sql.append("cpf = ?, ");
                valores.add(p.getCpf());
            }

            sql.append("endereco_id = ? ");
            valores.add(p.getEndereco());
            if (p.getEndereco() == 0){
                throw new IllegalArgumentException("Endereço é obrigatorio ao editar Pessoa");
            }


            sql.append(" WHERE id = ?");
            valores.add(p.getId());

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

                for (int i = 0; i < valores.size(); i++) {
                    stmt.setObject(i + 1, valores.get(i));
                }

                int linhasAfetadas = stmt.executeUpdate();
                if (linhasAfetadas == 0) {
                    throw new RuntimeException("Nenhuma pessoa encontrada com o ID informado " + p.getId());
                }
                return linhasAfetadas > 0;



            } catch (SQLException ex) {
                throw new RuntimeException("Erro ao editar pessoa: " + ex.getMessage());
            }
        }

        private static final String DELETAR = "DELETE FROM pessoa WHERE id = ? ";

        public boolean deletarPesssoa(int id) {

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(DELETAR)) {

                stmt.setInt(1, id);

                int linhasAfetadas = stmt.executeUpdate();
                if (linhasAfetadas == 0){
                    System.out.println("Nenhuma pessoa encontrada com o ID informado");
                }
                else {System.out.println("Pessoa Deletada com sucesso ");}
                return linhasAfetadas > 0;

            } catch (SQLException e) {
                throw new RuntimeException("Erro ao deletar Endereço: " + e.getMessage());
            }

        }

    private static final String SQL_BUSCAR_TODOS = "SELECT * FROM pessoa ORDER BY id";

    public List<Pessoa> buscarTodasPessoas() {
        List<Pessoa> pessoas = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_BUSCAR_TODOS);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                pessoas.add(mapear(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar pessoas: " + e.getMessage());
        }

        return pessoas;
    }

    private static final String SQL_BUSCAR_ID = "SELECT * FROM pessoa WHERE id = ?";

    public Optional<Pessoa> buscarPessoaPorID(Integer id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_BUSCAR_ID)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar Pessoa por ID: " + e.getMessage(), e);
        }
        return Optional.empty();
    }


    private static final String SQL_BUSCAR_NOME = "SELECT * FROM pessoa WHERE nome ILIKE ? ORDER BY nome";

    public Optional<Pessoa> buscarPessoaPorNome(String nome) {

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_BUSCAR_NOME)) {

            stmt.setString(1, "%" + nome + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    return Optional.of(mapear(rs));

                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar Pessoa por Nome: " + e.getMessage());
        }
        return Optional.empty();
    }

    private static final String SQL_BUSCAR_IDADE =
            "SELECT * FROM pessoa WHERE data_nascimento BETWEEN ? AND ?";

    public Optional<Pessoa> buscarPessoaAno(Pessoa pessoa) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_BUSCAR_IDADE)) {

            if (pessoa.getDataNascimento() == null || pessoa.getDataNascimentoInicio() == null) {
                throw new IllegalArgumentException("Datas não podem ser nulas");
            }

            stmt.setDate(1, Date.valueOf(pessoa.getDataNascimentoInicio()));
            stmt.setDate(2, Date.valueOf(pessoa.getDataNascimento()));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar Pessoa por ANO: " + e.getMessage(), e);
        }
        return Optional.empty();
    }






    private Pessoa mapear(ResultSet rs) throws SQLException {
        return new Pessoa(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getDate("data_nascimento").toLocalDate(),
                rs.getString("sobrenome"),
                rs.getString("cpf"),
                rs.getInt("endereco_id")
        );
    }









}


