package com.ecommerce.entity;

import com.ecommerce.enums.OrderStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    // -----------------
    // Primary Key
    // -----------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // -----------------
    // Order Ownership
    // -----------------

    /*
     * Many orders can belong to one user
     */
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // -----------------
    // Order State
    // -----------------

    /*
     * CREATED → PAID → SHIPPED → DELIVERED
     * CANCELLED can occur from CREATED or PAID
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    // -----------------
    // Financial Snapshot
    // -----------------

    /*
     * Total amount at time of order creation.
     * Never recomputed from product table.
     */
    @Column(nullable = false)
    private double totalAmount;

    // -----------------
    // Audit
    // -----------------

    @Column(nullable = false)
    private LocalDateTime createdAt;

    // -----------------
    // Constructors
    // -----------------
    public Order() {
        // Required by JPA
    }

    // -----------------
    // Getters & Setters
    // -----------------
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    /*
     * Order ownership never changes
     */
    public void setUser(User user) {
        this.user = user;
    }

    public OrderStatus getStatus() {
        return status;
    }

    /*
     * Status transitions must be validated in service layer
     */
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    /*
     * Stored once during order creation
     */
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /*
     * Set only once during order creation
     */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
