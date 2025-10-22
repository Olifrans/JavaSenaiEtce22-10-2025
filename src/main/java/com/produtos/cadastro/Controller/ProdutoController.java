package com.produtos.cadastro.Controller;


import com.produtos.cadastro.Produto.Produtos;
import com.produtos.cadastro.Servicos.ProdutoServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoServices services;

    public ProdutoController(ProdutoServices services) {
        this.services = services;
    }
    @GetMapping
    public List<Produtos> carregaProdutos(){
        return services.listaDeProdutos();
    }
    @PostMapping
    public Produtos salvarNovoProduto(@RequestBody Produtos produto){
        return services.cadastraNovoProduto(produto);
    }
    @DeleteMapping("/{id}")
    public void deletarPruduto(@PathVariable Long id){
        services.excluirProduto(id);
    }

    @GetMapping("/{id}")
    public Produtos buscarPrudutoId(@PathVariable Long id){
       return services.buscarProdutoID(id);
    }


    @PutMapping("/{id}")
    public Produtos atualizarProduto(@PathVariable Long id, @RequestBody Produtos produtoAlterado) {
        Produtos produtoExistente = services.buscarProdutoID(id);
        if (produtoExistente == null) return null;

        produtoExistente.setNome(produtoAlterado.getNome());
        produtoExistente.setDescricao(produtoAlterado.getDescricao());
        produtoExistente.setPreco(produtoAlterado.getPreco());

        return services.cadastraNovoProduto(produtoAlterado);
    }

}
