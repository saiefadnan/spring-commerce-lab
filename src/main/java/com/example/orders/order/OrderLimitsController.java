package com.example.orders.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.orders.config.OrderProperties;

import jakarta.annotation.PostConstruct;

@ConditionalOnBooleanProperty("app.features.order-limits")
@RestController
@RequestMapping("/api/orders")
public class OrderLimitsController {
    private static final Logger log = LoggerFactory.getLogger(OrderLimitsController.class);
    private final OrderProperties props;

    @PostConstruct
    void init(){
        log.info("OrderLimitsController created");
    }
    
    public OrderLimitsController(OrderProperties props) {
        this.props = props;
    }
    
    @GetMapping("/limits")
    public OrderLimitsResponse getLimits() {
        log.info("Order limits requested");
        log.debug("Limit: max={}", props.maxItemsPerOrder());
        return new OrderLimitsResponse(props.maxItemsPerOrder(), props.currency(), props.paymentTimeout().toMinutes());
    }
    
    public record OrderLimitsResponse(int maxItemsPerOrder, String currency, long paymentTimeoutMinutes) {}
}
