package com.example.management.repository;

import com.example.management.model.Employee;
import com.example.management.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    @Query("""
        SELECT p FROM Product p WHERE p.active=true AND
                    (LOWER(p.productName) LIKE LOWER(CONCAT('%', :keyword, '%'))) OR 
                            (LOWER(p.Category) LIKE LOWER(CONCAT('%', :keyword, '%')))
""")
    List<Product> searchproduct(String keyword);
}
