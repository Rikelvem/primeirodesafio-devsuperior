package com.devsuperior.desafio.primeiro.services;

import com.devsuperior.desafio.primeiro.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderDiscount {

    public double discount(Double basic, Double discount) {
        return basic * discount / 100.0;
    }
}
