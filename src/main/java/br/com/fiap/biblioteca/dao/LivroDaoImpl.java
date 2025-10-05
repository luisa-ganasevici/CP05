package br.com.fiap.biblioteca.dao;

import br.com.fiap.biblioteca.conexao.ConexaoBanco;
import br.com.fiap.biblioteca.model.Livro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LivroDaoImpl implements LivroDao {

    private Connection getConnection() throws SQLException {
        return ConexaoBanco.getConnection();
    }

    @Override
    public Livro cadastrar(Livro livro) throws Exception {
        String sql = "INSERT INTO LIVRO (ID, TITULO, AUTOR, ISBN, ANO_PUBLICACAO, EDITORA, DISPONIVEL) " +
                "VALUES (SEQ_LIVRO_ID.NEXTVAL, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[]{"ID"})) {

            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setString(3, livro.getIsbn());
            if (livro.getAnoPublicacao() != null)
                ps.setInt(4, livro.getAnoPublicacao());
            else
                ps.setNull(4, Types.INTEGER);
            ps.setString(5, livro.getEditora());
            ps.setString(6, livro.isDisponivel() ? "S" : "N");

            ps.executeUpdate();

            // recupera o ID gerado
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    livro.setId(rs.getLong(1));
                }
            }

            return livro;
        } catch (SQLException e) {
            throw new Exception("Erro ao cadastrar livro: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Livro> pesquisarPorId(Long id) throws Exception {
        String sql = "SELECT * FROM LIVRO WHERE ID = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao pesquisar por ID: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Livro> listar() throws Exception {
        String sql = "SELECT * FROM LIVRO ORDER BY TITULO";
        List<Livro> lista = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao listar livros: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public void atualizar(Livro livro) throws Exception {
        String sql = "UPDATE LIVRO SET TITULO=?, AUTOR=?, ISBN=?, ANO_PUBLICACAO=?, EDITORA=?, DISPONIVEL=? WHERE ID=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setString(3, livro.getIsbn());
            if (livro.getAnoPublicacao() != null)
                ps.setInt(4, livro.getAnoPublicacao());
            else
                ps.setNull(4, Types.INTEGER);
            ps.setString(5, livro.getEditora());
            ps.setString(6, livro.isDisponivel() ? "S" : "N");
            ps.setLong(7, livro.getId());

            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new SQLException("Livro não encontrado para atualizar (ID=" + livro.getId() + ")");
            }

        } catch (SQLException e) {
            throw new Exception("Erro ao atualizar livro: " + e.getMessage(), e);
        }
    }

    @Override
    public void remover(Long id) throws Exception {
        String sql = "DELETE FROM LIVRO WHERE ID = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new SQLException("Livro não encontrado para remoção (ID=" + id + ")");
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao remover livro: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Livro> pesquisarPorTitulo(String titulo) throws Exception {
        String sql = "SELECT * FROM LIVRO WHERE LOWER(TITULO) LIKE ? ORDER BY TITULO";
        List<Livro> lista = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + titulo.toLowerCase() + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao pesquisar por título: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public List<Livro> pesquisarPorAutor(String autor) throws Exception {
        String sql = "SELECT * FROM LIVRO WHERE LOWER(AUTOR) LIKE ? ORDER BY AUTOR";
        List<Livro> lista = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + autor.toLowerCase() + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao pesquisar por autor: " + e.getMessage(), e);
        }
        return lista;
    }

    private Livro mapRow(ResultSet rs) throws SQLException {
        Livro l = new Livro();
        l.setId(rs.getLong("ID"));
        l.setTitulo(rs.getString("TITULO"));
        l.setAutor(rs.getString("AUTOR"));
        l.setIsbn(rs.getString("ISBN"));
        Object anoObj = rs.getObject("ANO_PUBLICACAO");
        l.setAnoPublicacao(anoObj != null ? rs.getInt("ANO_PUBLICACAO") : null);
        l.setEditora(rs.getString("EDITORA"));
        String disp = rs.getString("DISPONIVEL");
        l.setDisponivel("S".equalsIgnoreCase(disp));
        return l;
    }
}
