package com.example.management.repository;

import com.example.management.model.Cartitem;
import com.example.management.model.Employee;
import com.example.management.model.Product;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartitemRepository extends JpaRepository<Cartitem,Long> {
    Cartitem findByEmployeeAndProduct(Employee employee, Product product);


    void deleteByEmployeeAndProduct(Employee employee, Product product);

    List<Cartitem> findByEmployee(Employee employee);

    void deleteByEmployee(Employee employee);
}



