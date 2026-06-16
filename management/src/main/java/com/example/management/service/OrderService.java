package com.example.management.service;

import com.example.management.dto.OrderResponse;
import com.example.management.model.*;
import com.example.management.repository.EmployeeRepository;
import com.example.management.repository.OrderRepository;
import io.micrometer.observation.ObservationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CartService cartService;
    private final OrderRepository orderRepository;
    private final EmployeeRepository employeeRepository;

    public Optional<OrderResponse> createorder(String  employeeid) {
        // Validate the Cart
        List<Cartitem> cartitems = cartService.getAllItm(employeeid);
        if(cartitems.isEmpty()){
            return Optional.empty();
        }

        //Validate the User
        Optional<Employee>employeeOptional=employeeRepository.findById(Long.valueOf(employeeid));
        if(employeeOptional.isEmpty()){
            return Optional.empty();
        }
        Employee employee = employeeOptional.get();

        //Calculate Total Price
        BigDecimal totalprice=cartitems.stream()
                .map(Cartitem::getPrice)
                .reduce(BigDecimal.ZERO,BigDecimal::add);
        //Create Order
        Order order = new Order();
        order.setEmployee(employee);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotal_Amount(totalprice);
        List<OrderItem> orderItems=cartitems.stream()
                .map(item -> new OrderItem(
                        null,
                        item.getProduct(),
                        item.getQuantity(),
                        item.getPrice(),
                        order
                )).toList();
                order.setItems(orderItems);
                Order savedOrder = orderRepository.save(order);


                //Clear The cart
                cartService.clearCart(employeeid);
                return Optional.of(mapToOrderResponse(savedOrder));
    }

    private  OrderResponse mapToOrderResponse(Order savedOrder){
        return new OrderResponse(
                savedOrder.getId(),
                savedOrder.getTotal_Amount(),
                savedOrder.getStatus(),
                savedOrder.getItems().stream().map(orderItem -> new OrderItem(
                        orderItem.getId(),
                        orderItem.getProduct().getId(),
                        orderItem.getQuantity(),
                        orderItem.getPrice(),
                        orderItem.getPrice().multiply(new BigDecimal(orderItem.getQuantity()))

                )).toList(),
                savedOrder.getCreatedAt()
        );
    }


}
