package br.com.fiap.biblioteca.dao;


import br.com.fiap.biblioteca.model.Livro;
import java.util.List;
import java.util.Optional;

    public interface LivroDao {
        Livro cadastrar(Livro livro) throws Exception;
        Optional<Livro> pesquisarPorId(Long id) throws Exception;
        List<Livro> listar() throws Exception;
        void atualizar(Livro livro) throws Exception;
        void remover(Long id) throws Exception;
        List<Livro> pesquisarPorTitulo(String titulo) throws Exception;
        List<Livro> pesquisarPorAutor(String autor) throws Exception;
    }
