package com.devsuperior.desafio.primeiro.services;

import org.springframework.stereotype.Service;

@Service
public class OrderShippingService {

    public double shipping(Double value) {
        if (value < 100.0) {
            return 20.0;
        } else if (value >= 100.0 && value <= 200.0) {
            return 12.0;
        } else {
            return 0.0;
        }
    }
}
