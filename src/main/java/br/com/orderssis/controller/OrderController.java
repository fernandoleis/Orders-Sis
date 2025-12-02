package br.com.orderssis.controller;

import br.com.orderssis.dto.OrderRequest;
import br.com.orderssis.dto.OrderResponse;
import br.com.orderssis.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {


    private final OrderService service;


    public OrderController(OrderService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<OrderResponse> create(@RequestBody OrderRequest request) {
        return ResponseEntity.ok(service.createOrder(request));
    }


    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> get(@PathVariable String id) {
        OrderResponse response = service.getOrder(id);
        return response == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(response);
    }
}