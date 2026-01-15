package com.ecommerce.repository;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

	
	
		List<OrderItem> findAllByOrder(Order order);
}



//Why
//
//Fetch items for a given order
//
//Used when building order details response