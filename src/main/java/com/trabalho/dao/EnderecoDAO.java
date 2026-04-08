package com.trabalho.dao;

import com.trabalho.connection.ConnectionFactory;
import com.trabalho.model.Endereco;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import java.sql.*;

public class EnderecoDAO {

    private static final String SQL_VERIFICAR_EXISTE =
            "SELECT id FROM endereco WHERE logradouro = ? AND numero = ? AND cidade = ? AND estado = ? AND pais = ?";

    private static final String SQL_INSERIR =
            "INSERT INTO endereco (logradouro,numero,cidade,estado,pais) VALUES ( ?, ?, ?, ?, ?)";

    public Endereco inserirSeNaoExistir(Endereco endereco) {
        try (Connection conn = ConnectionFactory.getConnection()) {

            try (PreparedStatement stmtVerificar = conn.prepareStatement(SQL_VERIFICAR_EXISTE)) {
                stmtVerificar.setString(1, endereco.getLogradouro());
                stmtVerificar.setInt(2, endereco.getNumero());
                stmtVerificar.setString(3, endereco.getCidade());
                stmtVerificar.setString(4, endereco.getEstado());
                stmtVerificar.setString(5, endereco.getPais());

                try (ResultSet rs = stmtVerificar.executeQuery()) {
                    if (rs.next()) {
                        int idExistente = rs.getInt("id");
                        endereco.setId(idExistente);
                        System.out.println("Endereço já existe com ID: " + idExistente);
                        return endereco;
                    }
                }
            }
            try (PreparedStatement stmtInserir = conn.prepareStatement(SQL_INSERIR, Statement.RETURN_GENERATED_KEYS)) {
                stmtInserir.setString(1, endereco.getLogradouro());
                stmtInserir.setInt(2, endereco.getNumero());
                stmtInserir.setString(3, endereco.getCidade());
                stmtInserir.setString(4, endereco.getEstado());
                stmtInserir.setString(5, endereco.getPais());

                int linhasAfetadas = stmtInserir.executeUpdate();
                if (linhasAfetadas > 0) {
                    try (ResultSet rs = stmtInserir.getGeneratedKeys()) {
                        if (rs.next()) {
                            endereco.setId(rs.getInt(1));
                        }
                    }
                }
                System.out.println(" Endereço inserido com ID: " + endereco.getId());
                return endereco;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir/verificar endereço: " + e.getMessage(), e);
        }
    }



    public boolean editarEndereco(Endereco e) {

        StringBuilder sql = new StringBuilder("UPDATE endereco SET ");
        List<Object> valores = new ArrayList<>();

        if (e.getLogradouro() != null) {
            sql.append("logradouro = ?, ");
            valores.add(e.getLogradouro());
        }

        if (e.getNumero() != 0) {
            sql.append("numero = ?, ");
            valores.add(e.getNumero());
        }

        if (e.getCidade() != null) {
            sql.append("cidade = ?, ");
            valores.add(e.getCidade());
        }

        if (e.getEstado() != null) {
            sql.append("estado = ?, ");
            valores.add(e.getEstado());
        }

        if (e.getPais() != null) {
            sql.append("pais = ?, ");
            valores.add(e.getPais());
        }

        // remove última vírgula
        sql.setLength(sql.length() - 2);

        sql.append(" WHERE id = ?");
        valores.add(e.getId());

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < valores.size(); i++) {
                stmt.setObject(i + 1, valores.get(i));
            }

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas == 0) {
                throw new RuntimeException("Nenhuma pessoa encontrada com o ID informado");
            }
            return linhasAfetadas > 0;

        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao editar endereço: " + ex.getMessage());
        }
    }

    private static final String DELETAR = "DELETE FROM endereco WHERE id = ? ";

    public boolean deletarEndereco(int id) {

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(DELETAR)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas == 0){
                System.out.println("Nenhum endereço encontrada com o ID informado");
            }
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar Endereço: " + e.getMessage());
        }

    }

    private static final String SQL_BUSCAR_TODOS = "SELECT * FROM endereco ORDER BY id";

    public List<Endereco> buscarTodosEndereços() {
        List<Endereco> enderecos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_BUSCAR_TODOS);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                enderecos.add((mapear(rs)));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar livros: " + e.getMessage());
        }
        return enderecos;
    }


    private static final String SQL_BUSCAR_ID = "SELECT * FROM endereco WHERE id = ?";

    public Optional<Endereco> buscarEnderecoPorID(Integer id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_BUSCAR_ID)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar Endereço por ID: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    private static final String SQL_BUSCAR_LOGRADOURO = "SELECT * FROM endereco WHERE logradouro = ?";

    public Optional<Endereco> buscarEnderecoPorLogradouro(String logradouro) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_BUSCAR_LOGRADOURO)) {

            stmt.setString(1, logradouro);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar Endereço por Logradouro : " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    private static final String SQL_BUSCAR_ESTADO = "SELECT * FROM endereco WHERE estado = ?";

    public Optional<Endereco> buscarEnderecoPorEstado(String estado) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_BUSCAR_ESTADO)) {

            stmt.setString(1, estado);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar Endereço por Logradouro : " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    private static final String SQL_BUSCAR_CIDADE = "SELECT * FROM endereco WHERE cidade = ?";

    public List<Endereco> buscarEnderecoPorCidade(String cidade) {
        List<Endereco> enderecos = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_BUSCAR_CIDADE)) {

            stmt.setString(1, cidade);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                     enderecos.add(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar Endereço por Cidade : " + e.getMessage(), e);
        }
        return enderecos;
    }



    private Endereco mapear(ResultSet rs) throws SQLException {
        return new Endereco(
                rs.getInt("id"),
                rs.getString("logradouro"),
                rs.getInt("numero"),
                rs.getString("cidade"),
                rs.getString("estado"),
                rs.getString("pais")
        );
    }

}

