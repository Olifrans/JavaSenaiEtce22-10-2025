package com.produtos.cadastro.Servicos;

import com.produtos.cadastro.Interfaces.ProdutoRepository;
import com.produtos.cadastro.Produto.Produtos;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoServices {
    private final ProdutoRepository repository;

    public ProdutoServices(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produtos> listaDeProdutos(){
        return repository.findAll();
    }

    public Produtos cadastraNovoProduto(Produtos produto){
        return repository.save(produto);
    }

    public void excluirProduto(Long id){
        repository.deleteById(id);
    }

    public Produtos buscarProdutoID (Long id){
        return repository.findById(id).orElse(null);
    }
}
