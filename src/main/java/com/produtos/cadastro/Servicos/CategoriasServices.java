package com.produtos.cadastro.Servicos;

import com.produtos.cadastro.Interfaces.CategoriaRepository;
import com.produtos.cadastro.Produto.Categorias;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriasServices {
    private final CategoriaRepository repository;

    public CategoriasServices(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<Categorias> listaDeCategorias(){
        return repository.findAll();
    }

    public Categorias cadastraNovaCategoria(Categorias categorias){
        return repository.save(categorias);
    }

    public void excluirCategorias(Long id){
        repository.deleteById(id);
    }

    public Categorias buscarCategoriasID (Long id){
        return repository.findById(id).orElse(null);
    }
}
