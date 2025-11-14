package com.devsuperior.desafio.primeiro.services;

import com.devsuperior.desafio.primeiro.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private OrderShippingService orderShippingService;

    private OrderDiscount orderDiscount;

    public OrderService (OrderShippingService orderShippingService, OrderDiscount orderDiscount) {
        this.orderShippingService = orderShippingService;
        this.orderDiscount = orderDiscount;
    }

    public double total(Order order) {
        double shipping = orderShippingService.shipping(order.getBasic());
        double discount = orderDiscount.discount(order.getBasic(), order.getDiscount());
        return order.getBasic() - discount + shipping;
    }

}
