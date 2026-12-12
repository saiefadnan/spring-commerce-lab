package com.example.orders.order;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.orders.config.OrderProperties;

@RestController
@RequestMapping("/api/orders")
public class OrderLimitsController {
    private final OrderProperties props;

    public OrderLimitsController(OrderProperties props) {
        this.props = props;
    }
    
    @GetMapping("/limits")
    public OrderLimitsResponse getLimits() {
        return new OrderLimitsResponse(props.maxItemsPerOrder(), props.currency(), props.paymentTimeout().toMinutes());
    }
    
    public record OrderLimitsResponse(int maxItemsPerOrder, String currency, long paymentTimeoutMinutes) {}
}
