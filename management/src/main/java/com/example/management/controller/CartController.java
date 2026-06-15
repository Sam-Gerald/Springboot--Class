package com.example.management.controller;


import com.example.management.dto.CartitemRequest;
import com.example.management.model.Cartitem;
import com.example.management.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/cart")
public class CartController {

    private final CartService cartService;


    @PostMapping
    public ResponseEntity<String> addcartitems(
            @RequestHeader("X-User-ID") String employeeid,
            @RequestBody CartitemRequest request) {
        if (!cartService.addcartitems(employeeid, request)) {
            return ResponseEntity.badRequest().body("Product is out of stock or User is not Found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body("Product is added to cart");
    }

    @DeleteMapping("/{productid}")
    public ResponseEntity<Void> removefromcart(@RequestHeader("X-User-ID") String employeeid, @PathVariable Long productid) {
        boolean delete = cartService.deletefromcartitem(employeeid, productid);
        return delete ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<Cartitem>> getAllCart(@RequestHeader("X-User-ID") String employeeId) {
        return ResponseEntity.ok(cartService.getAllItm(employeeId));
    }
}
