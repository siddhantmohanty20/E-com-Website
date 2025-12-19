package com.siddhant.ecom_project.repo;

import com.siddhant.ecom_project.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {

    @Query("Select p from Product p where " +
            "Lower(p.name) Like Lower(concat('%', :keyword, '%')) or "+
            "Lower(p.description) Like Lower(concat('%', :keyword, '%')) or "+
            "Lower(p.brand) Like Lower(concat('%', :keyword, '%')) or " +
            "Lower(p.category) Like Lower(concat('%', :keyword, '%'))")
    List<Product> searchProducts(String keyword);
}
