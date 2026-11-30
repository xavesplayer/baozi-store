package com.uninter.baozi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uninter.baozi.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
