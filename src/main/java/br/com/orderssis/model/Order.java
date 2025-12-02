package br.com.orderssis.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {


    @Id
    private String id;


    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "order_id")
    private List<OrderItem> items;


    private BigDecimal total;


    public Order() {
    }


    public Order(String id, List<OrderItem> items, BigDecimal total) {
        this.id = id;
        this.items = items;
        this.total = total;
    }


    public String getId() {
        return id;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public BigDecimal getTotal() {
        return total;
    }
}