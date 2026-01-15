package com.ecommerce.service;

import com.ecommerce.api.entity.*;
import com.ecommerce.entity.*;
import com.ecommerce.enums.OrderStatus;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.api.repository.*;

import com.ecommerce.repository.OrderItemRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;



@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartService cartService;
    private final ProductRepository productRepository;

    public OrderService(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            CartService cartService,
            ProductRepository productRepository
    ) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartService = cartService;
        this.productRepository = productRepository;
    }
    // -----------------------------
    // Create order from cart
    // -----------------------------
	
	
	public Order placeOrder(User user) {

		//Fetch cart items 
		List<CartItem> cartItems = cartService.getCartItems(user);
		if (cartItems.isEmpty()) {
			throw new BusinessException("Cart is empty");

		}
		
		//Create order
		Order order = new Order();
		order.setUser(user);
		order.setStatus(OrderStatus.CREATED);
		order.setCreatedAt(LocalDateTime.now());
		
		
	double totalAmount = 0.0;
	
    // Save order early to get order_id
	order = orderRepository.save(order);

	
	//convert cartitems to ---->> order items 
	for (CartItem cartItem : cartItems) {
		Product product = cartItem.getProduct();
		//Stock validation (again for safety)
		if (product.getStock() < cartItem.getQuantity()) {
			throw new BusinessException("Insufficient stock for product: " + product.getName());
		}
	
	//Reduce stock 
		product.setStock(product.getStock() - cartItem.getQuantity());
		productRepository.save(product);  
//		Save updated stock immediately
		
		
		
		 // Create OrderItem (snapshot of price and product details)
        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(order);
        orderItem.setProductId(product.getId());
        orderItem.setProductName(product.getName());
        orderItem.setProductPrice(product.getPrice());
        orderItem.setQuantity(cartItem.getQuantity());

        orderItemRepository.save(orderItem);
        
        //calculate total amount
        totalAmount += product.getPrice() * cartItem.getQuantity();
        
        //
		
	}
	
	//update order total amount

	order.setTotalAmount(totalAmount);
	orderRepository.save(order);

	
	//clear cart

Cart cart  = cartService.getOrCreateCart(user);
cartService.clearCart(cart);	
	return order;
	
	}
	
	 // -----------------------------
    // Get user's orders
    // -----------------------------
		
	public List<Order>getMyOrders(User user){
		return orderRepository.findAllByUser(user);
	}
	
	//--------------------
	//Get single order (ownership safe)
	//-------------------------
	 public Order getOrderById(Long orderId, User user) {
	        return orderRepository.findByIdAndUser(orderId, user)
	                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
	    }
	}
		
		
			
	