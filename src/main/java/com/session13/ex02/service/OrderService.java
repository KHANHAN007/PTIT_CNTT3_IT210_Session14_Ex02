package com.session13.ex02.service;

import com.session13.ex02.entity.Order;
import com.session13.ex02.entity.Product;
import com.session13.ex02.repository.OrderRepository;
import com.session13.ex02.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;

    @Transactional
    public void cancelOrder(Long orderId){
        Order order = orderRepo.findById(orderId).orElseThrow(()-> new RuntimeException("Order not found"));
        order.setStatus("CANCELLED");

        Product product = productRepo.findById(order.getProductId()).orElseThrow(()-> new RuntimeException("Product not found"));
        product.setStock(product.getStock() + order.getQuantity());
    }
}
