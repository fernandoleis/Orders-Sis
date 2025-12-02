package br.com.orderssis.service;

import br.com.orderssis.dto.OrderRequest;
import br.com.orderssis.dto.OrderResponse;
import br.com.orderssis.model.Order;
import br.com.orderssis.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderService {


    private final OrderRepository repository;


    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }


    public OrderResponse createOrder(OrderRequest request) {
        BigDecimal total = request.items().stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);


        Order order = new Order(request.id(), request.items(), total);
        repository.save(order);


        return new OrderResponse(order.getId(), order.getItems(), order.getTotal());
    }


    public OrderResponse getOrder(String id) {
        return repository.findById(id)
                .map(o -> new OrderResponse(o.getId(), o.getItems(), o.getTotal()))
                .orElse(null);
    }
}