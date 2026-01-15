package com.ecommerce.controller;

import com.ecommerce.dto.response.MessageResponse;
import com.ecommerce.dto.response.OrderItemResponse;
import com.ecommerce.dto.response.OrderResponse;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.User;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.repository.OrderItemRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.OrderLifecycleService;
import com.ecommerce.service.OrderQueryService;
import com.ecommerce.service.OrderService;

import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final OrderLifecycleService orderLifecycleService;
    private final OrderQueryService orderQueryService;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;

    public OrderController(
            OrderService orderService,
            OrderLifecycleService orderLifecycleService,
            OrderQueryService orderQueryService,
            OrderItemRepository orderItemRepository,
            UserRepository userRepository
    ) {
        this.orderService = orderService;
        this.orderLifecycleService = orderLifecycleService;
        this.orderQueryService = orderQueryService;
        this.orderItemRepository = orderItemRepository;
        this.userRepository = userRepository;
    }

    // -----------------------------
    // Place order
    // -----------------------------
    @PostMapping
    public OrderResponse placeOrder(
            @AuthenticationPrincipal String username
    ) {
        User user = getUser(username);
        Order order = orderService.placeOrder(user);
        return buildOrderResponse(order);
    }

    // -----------------------------
    // Get my orders (NON-PAGED)
    // -----------------------------
    @GetMapping
    public List<OrderResponse> myOrders(
            @AuthenticationPrincipal String username
    ) {
        User user = getUser(username);
        return orderService.getMyOrders(user)
                .stream()
                .map(this::buildOrderResponse)
                .collect(Collectors.toList());
    }

    // -----------------------------
    // Get my orders (PAGED)
    // -----------------------------
    @GetMapping("/paged")
    public Page<OrderResponse> myOrdersPaged(
            @AuthenticationPrincipal String username,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        User user = getUser(username);
        return orderQueryService
                .getMyOrders(user, page, size)
                .map(this::buildOrderResponse);
    }

    // -----------------------------
    // Cancel order
    // -----------------------------
    @PutMapping("/{id}/cancel")
    public MessageResponse cancelOrder(
            @PathVariable Long id,
            @AuthenticationPrincipal String username
    ) {
        User user = getUser(username);
        orderLifecycleService.cancelOrder(id, user);
        return new MessageResponse("Order cancelled");
    }

    // -----------------------------
    // Return order
    // -----------------------------
    @PutMapping("/{id}/return")
    public MessageResponse returnOrder(
            @PathVariable Long id,
            @AuthenticationPrincipal String username
    ) {
        User user = getUser(username);
        orderLifecycleService.returnOrder(id, user);
        return new MessageResponse("Order returned");
    }

    // -----------------------------
    // Helper: Load User
    // -----------------------------
    private User getUser(String username) {
        return userRepository
                .findByUsernameAndDeletedFalse(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );
    }

    // -----------------------------
    // DTO Mapping Helper
    // -----------------------------
    private OrderResponse buildOrderResponse(Order order) {

        List<OrderItem> items =
                orderItemRepository.findAllByOrder(order);

        List<OrderItemResponse> itemResponses =
                items.stream().map(item -> {
                    OrderItemResponse r = new OrderItemResponse();
                    r.setProductName(item.getProductName());
                    r.setPrice(item.getProductPrice());
                    r.setQuantity(item.getQuantity());
                    return r;
                }).collect(Collectors.toList());

        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getId());
        response.setStatus(order.getStatus().name());
        response.setTotalAmount(order.getTotalAmount());
        response.setCreatedAt(order.getCreatedAt());
        response.setItems(itemResponses);

        return response;
    }
}
