package com.giovanabeltrame.aprirestful.repository;

import com.giovanabeltrame.aprirestful.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
