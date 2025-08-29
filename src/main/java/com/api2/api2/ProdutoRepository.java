package com.api2.api2;

import java.util.List;

public interface ProdutoRepository {

    void deleteAllById(Long id);

    List findAll();

    Produto save(Produto produto);
}
