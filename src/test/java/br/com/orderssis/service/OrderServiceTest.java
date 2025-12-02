package br.com.orderssis.service;

import br.com.orderssis.dto.OrderRequest;
import br.com.orderssis.dto.OrderResponse;
import br.com.orderssis.model.OrderItem;
import br.com.orderssis.repository.OrderRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;


class OrderServiceTest {


    private final OrderRepository repository = mock(OrderRepository.class);
    private final OrderService service = new OrderService(repository);


    @Test
    void testCreateOrder() {
        OrderRequest request = new OrderRequest(
                "123",
                List.of(new OrderItem("SKU1", 2, BigDecimal.valueOf(10)))
        );


        OrderResponse response = service.createOrder(request);


        assertEquals("123", response.id());
        assertEquals(BigDecimal.valueOf(20), response.total());
    }
}