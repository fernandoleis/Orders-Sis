package br.com.orderssis.dto;

import br.com.orderssis.model.OrderItem;

import java.math.BigDecimal;
import java.util.List;


public record OrderResponse(String id, List<OrderItem> items, BigDecimal total) {
}
