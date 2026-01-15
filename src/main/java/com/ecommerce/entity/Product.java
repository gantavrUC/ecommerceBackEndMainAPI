package com.ecommerce.entity;

import com.ecommerce.enums.ProductStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    // -----------------
    // Primary Key
    // -----------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // -----------------
    // Basic Product Info
    // -----------------
    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private double price;

    // -----------------
    // Inventory
    // -----------------
    @Column(nullable = false)
    private int stock;

    // ACTIVE / OUT_OF_STOCK / DISABLED
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status;

    // -----------------
    // Relationships
    // -----------------
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    // Soft delete flag
    @Column(nullable = false)
    private boolean deleted = false;

    // -----------------
    // Constructors
    // -----------------
    public Product() {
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

    public String getName() {
        return name;
    }

    /*
     * Product name should be clear and searchable
     */
    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    /*
     * Long description for UI display
     */
    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    /*
     * Price is stored as snapshot value.
     * (Payment rounding handled later)
     */
    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    /*
     * Stock represents physical availability
     */
    public void setStock(int stock) {
        this.stock = stock;
    }

    public ProductStatus getStatus() {
        return status;
    }

    /*
     * Status is a business decision, not stock-based
     */
    public void setStatus(ProductStatus status) {
        this.status = status;
    }

    public Category getCategory() {
        return category;
    }

    /*
     * Every product must belong to exactly one category
     */
    public void setCategory(Category category) {
        this.category = category;
    }

    public boolean isDeleted() {
        return deleted;
    }

    /*
     * Soft delete for safety & audit
     */
    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}
