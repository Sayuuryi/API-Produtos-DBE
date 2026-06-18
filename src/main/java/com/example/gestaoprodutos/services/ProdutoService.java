package com.example.gestaoprodutos.services;

import com.example.gestaoprodutos.model.Produto;
import com.example.gestaoprodutos.repositories.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> buscarTodos() {
        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Produto criar(Produto produto) {
        return repository.save(produto);
    }

    public Produto atualizar(Long id, Produto produto) {
        Produto produtoBanco = repository.findById(id).orElse(null);

        if (produtoBanco == null) {
            return null;
        }

        produtoBanco.setNome(produto.getNome());
        produtoBanco.setDescricao(produto.getDescricao());
        produtoBanco.setPreco(produto.getPreco());
        produtoBanco.setQuantidade(produto.getQuantidade());
        produtoBanco.setPeso(produto.getPeso());
        produtoBanco.setTamanho(produto.getTamanho());

        return repository.save(produtoBanco);
    }

    public boolean deletar(Long id) {
        Produto produto = repository.findById(id).orElse(null);

        if (produto == null) {
            return false;
        }

        repository.delete(produto);
        return true;
    }
}
