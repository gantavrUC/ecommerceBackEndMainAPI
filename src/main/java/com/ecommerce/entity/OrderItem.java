package com.ecommerce.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {

    // -----------------
    // Primary Key
    // -----------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // -----------------
    // Relationship
    // -----------------

    /*
     * Many order items belong to one order
     */
    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    // -----------------
    // Product Snapshot
    // -----------------

    /*
     * We DO NOT reference Product entity here.
     * Orders must survive product deletion or price changes.
     */
    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private double productPrice;

    // -----------------
    // Quantity
    // -----------------
    @Column(nullable = false)
    private int quantity;

    // -----------------
    // Constructors
    // -----------------
    public OrderItem() {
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

    public Order getOrder() {
        return order;
    }

    /*
     * Order reference is mandatory
     */
    public void setOrder(Order order) {
        this.order = order;
    }

    public Long getProductId() {
        return productId;
    }

    /*
     * Snapshot of product ID at purchase time
     */
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    /*
     * Snapshot of product name
     */
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    /*
     * Snapshot of product price
     */
    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    /*
     * Quantity purchased (validated earlier)
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
