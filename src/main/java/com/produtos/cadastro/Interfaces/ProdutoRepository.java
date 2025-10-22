package com.produtos.cadastro.Interfaces;

import com.produtos.cadastro.Produto.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produtos, Long> {
}
