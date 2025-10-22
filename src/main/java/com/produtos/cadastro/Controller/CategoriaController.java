package com.produtos.cadastro.Controller;


import com.produtos.cadastro.Produto.Categorias;
import com.produtos.cadastro.Produto.Produtos;
import com.produtos.cadastro.Servicos.CategoriasServices;
import com.produtos.cadastro.Servicos.ProdutoServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriasServices services;

    public CategoriaController(CategoriasServices services) {
        this.services = services;
    }

    @GetMapping
    public List<Categorias> carregaCategorias(){
        return services.listaDeCategorias();
    }

    @PostMapping
    public Categorias salvarNovoCategorias(@RequestBody Categorias categorias){
        return services.cadastraNovaCategoria(categorias);
    }

    @DeleteMapping("/{id}")
    public void deletarCategorias(@PathVariable Long id){
        services.excluirCategorias(id);
    }

    @GetMapping("/{id}")
    public Categorias buscarPrudutoId(@PathVariable Long id){
       return services.buscarCategoriasID(id);
    }

    @PutMapping("/{id}")
    public Categorias atualizarCategorias(@PathVariable Long id, @RequestBody Categorias categoriasAlterada) {
        Categorias categoriasExistente = services.buscarCategoriasID(id);

        if (categoriasExistente == null) return null;
        categoriasExistente.setNome(categoriasAlterada.getNome());

        return services.cadastraNovaCategoria(categoriasAlterada);
    }

}
