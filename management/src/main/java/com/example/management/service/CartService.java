package com.example.management.service;

import com.example.management.dto.CartitemRequest;
import com.example.management.model.Cartitem;
import com.example.management.model.Employee;
import com.example.management.model.Product;
import com.example.management.repository.CartitemRepository;
import com.example.management.repository.EmployeeRepository;
import com.example.management.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class CartService {

    private final ProductRepository productRepository;
    private final EmployeeRepository employeeRepository;
    private final CartitemRepository cartitemRepository;

    public boolean  addcartitems(String employeeid, CartitemRequest request) {
        Optional<Product> productOpt = productRepository.findById(request.getProductid());
        if(productOpt.isEmpty()){
            return false;
        }

        Product product = productOpt.get();
        if(product.getStockQuantity() < request.getQuantity()){ // This Checks If the Product quantity present there is less the required amount tye return false
            return false;
        }

        Optional<Employee> employeeOpt = employeeRepository.findById(Long.valueOf((employeeid)));
        if(employeeOpt.isEmpty()){
            return false;
        }

        Employee employee = employeeOpt.get();
        Cartitem existingcartitem = cartitemRepository.findByEmployeeAndProduct(employee, product);

        if(existingcartitem != null){

            // The required Cart is there
            // so now we update the total quantity of that Product and its Price
            existingcartitem.setQuantity
                    (existingcartitem.getQuantity()+request.getQuantity());

            existingcartitem.setPrice
                    (product.getPrice().multiply
                            (BigDecimal.valueOf(existingcartitem.getQuantity())));

            cartitemRepository.save(existingcartitem);
        }
        else{
            Cartitem cartitem = new Cartitem();
            cartitem.setEmployee(employee);
            cartitem.setProduct(product);
            cartitem.setQuantity(product.getStockQuantity());
            cartitem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
            cartitemRepository.save(cartitem);
        }
        return true;
    }

    @Transactional
    public boolean deletefromcartitem(String employeeid, Long productid) {
        Optional<Product> productOPt = productRepository.findById(productid);
        Optional<Employee> employeeOpt = employeeRepository.findById(Long.valueOf(employeeid));

        if(productOPt.isPresent() && employeeOpt.isPresent()){
            cartitemRepository.deleteByEmployeeAndProduct(employeeOpt.get(), productOPt.get());
            return true;
        }
        return  false;
    }

    public List<Cartitem> getAllItm(String employeeId) {
        Optional<Employee> emp = employeeRepository.findById(Long.valueOf(employeeId));

        return employeeRepository.findById(Long.valueOf(employeeId))
                .map(cartitemRepository::findByEmployee)
                .orElseGet(List::of);
    }

    public void clearCart(String employeeid){
        employeeRepository.findById(Long.valueOf(employeeid)).ifPresent(cartitemRepository::deleteByEmployee);
    }
}
