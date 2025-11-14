package com.devsuperior.desafio.primeiro;

import com.devsuperior.desafio.primeiro.entities.Order;
import com.devsuperior.desafio.primeiro.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Locale;
import java.util.Scanner;

@SpringBootApplication
public class PrimeiroApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(PrimeiroApplication.class, args);
	}

	@Autowired
	private OrderService orderService;

	@Override
	public void run(String... args) throws Exception {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter order code: ");
		Integer code = sc.nextInt();

		System.out.println("Enter base value: ");
		Double basic = sc.nextDouble();

		System.out.println("Enter discount percentage: ");
		Double discount = sc.nextDouble();

		Order order = new Order();
		order.setCode(code);
		order.setBasic(basic);
		order.setDiscount(discount);

		System.out.println("Order code: " + order.getCode());
		System.out.println("Total order value: " + String.format("%.2f", orderService.total(order)));
	}
}
