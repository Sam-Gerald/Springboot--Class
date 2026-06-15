package com.example.management.controller;


import com.example.management.dto.EmployeeResponse;
import com.example.management.dto.ProductResponse;
import com.example.management.model.Product;
import com.example.management.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor

public class ProductController {
    private final ProductService productService;


    @PostMapping("/prod")
    public String addproduct(@RequestBody Product product){
        return productService.addproduct(product);
    }

    @GetMapping("/prod")
    public ResponseEntity<List<ProductResponse>> getallproducts() {
        // Add () at the end of the method call
        return ResponseEntity.ok(productService.getAllprodList());  // status 200 and response body
    }

    @PutMapping("/prod/{id}")
    public  ResponseEntity<ProductResponse> updateprod(@PathVariable Long id, @RequestBody Product prod){
        ProductResponse productResponse = productService.updateprod(id, prod);
        if(productResponse == null){
            return ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok(productResponse);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteproduct(@PathVariable long id) {
        // FIX: Invoke the service method by passing 'id' with parentheses
        return ResponseEntity.ok(productService.deleteproduct(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getidprod(@PathVariable Long id){
        ProductResponse product = productService.getproductbydid(id);
        if(product == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }
    @GetMapping({"/search"})
    public ResponseEntity<List<ProductResponse>> searchproduct(@RequestParam String keyword){
        return ResponseEntity.ok((List<ProductResponse>) productService.searchproduct(keyword));
    }
}
