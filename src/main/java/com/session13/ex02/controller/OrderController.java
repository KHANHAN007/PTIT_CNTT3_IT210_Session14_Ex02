package com.session13.ex02.controller;

import com.session13.ex02.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping("/cancel")
    public String showForm() {
        return "cancel";
    }

    @PostMapping("/cancel")
    public String cancel(@RequestParam Long orderId) {
        orderService.cancelOrder(orderId);
        return "result";
    }
}