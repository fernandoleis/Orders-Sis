package br.com.orderssis.dto;

import br.com.orderssis.model.OrderItem;

import java.util.List;


public record OrderRequest(String id, List<OrderItem> items) {
}