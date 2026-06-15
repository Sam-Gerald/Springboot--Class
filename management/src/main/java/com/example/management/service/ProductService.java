package com.example.management.service;


import com.example.management.dto.ProductResponse;
import com.example.management.model.Product;
import com.example.management.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class ProductService {
    private final ProductRepository productRepository;
    public String deleteproduct;


    public String addproduct(Product product) { // Post Meathod
        productRepository.save(product);
        return "Product  is Added Successfully ...";
    }
    public List<ProductResponse> getAllprodList() { //Get all

        return productRepository.findAll().stream()
                .map(this::maptoProductResponse)
                .collect(Collectors.toList());

    }

    public ProductResponse updateprod(long id, Product prod){ //Put Method
        Product product = productRepository.findById(id).orElse(null);
        if(product == null){
            return null;
        }
        product.setProductName(prod.getProductName());
        product.setDiscription(prod.getDiscription());
        product.setPrice(prod.getPrice());
        product.setStockQuantity(prod.getStockQuantity());
        product.setCategory(prod.getCategory());
        product.setImageUrl(prod.getImageUrl());
        product.setActive(prod.getActive());
        productRepository.save(product);
        return productRepository.findById(id).map(this::maptoProductResponse).orElse(null);
    }

    public String deleteproduct (Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("The Product is not found for the Id: " +id));
        product.setActive(false);
        productRepository.save(product);
        return  "Product Deactivated";
    }

    public ProductResponse getproductbydid(Long id) {// get product by Id
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("The Product is not found for the Id: " +id));
        return maptoProductResponse(product);
//        return productRepository.findById(id).map(this::maptoProductResponse).orElse(null);
    }
    private ProductResponse maptoProductResponse(Product product){
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setProductName(product.getProductName());
        response.setDiscription(product.getDiscription());
        response.setPrice(product.getPrice());
        response.setStockQuantity(product.getStockQuantity());
        response.setImageUrl(product.getImageUrl());
        response.setCategory(product.getCategory());
        response.setActive(product.getActive());

        return response;
    }

    public Object searchproduct(String keyword) {
        return productRepository.searchproduct(keyword).stream().map(this::maptoProductResponse).collect(Collectors.toList());
    }
}
