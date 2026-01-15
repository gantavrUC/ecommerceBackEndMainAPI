package com.ecommerce.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "cart_items",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"cart_id", "product_id"})
    }
)
public class CartItem {

    // -----------------
    // Primary Key
    // -----------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // -----------------
    // Relationships
    // -----------------

    /*
     * Many cart items belong to one cart
     */
    @ManyToOne
    @JoinColumn(name = "cart_id", nullable = false)
    private Cart cart;

    /*
     * Each cart item refers to one product
     */
//    Many CartItems → One Product
//    1 product can be:
//    in 1 cart
//    in 1,000 carts
//    in 1,000,000 carts
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // -----------------
    // Quantity
    // -----------------
    @Column(nullable = false)
    private int quantity;

    // -----------------
    // Constructors
    // -----------------
    public CartItem() {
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

    public Cart getCart() {
        return cart;
    }

    /*
     * Cart reference is mandatory
     */
    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public Product getProduct() {
        return product;
    }

    /*
     * Product reference is mandatory
     */
    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    /*
     * Quantity must be validated in service layer:
     * > 0 and <= stock
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}




//A product can appear only once per cart
//Same product can appear in different carts


//
//What CartItem actually represents
//“One specific product inside one specific cart with a quantity”
//It is a bridge entity:
//Cart ←→ CartItem ←→ Product

//
//It is a bridge entity that resolves a many-to-many relationship between Cart and Product with extra data (quantity).


//
//✔ Same product → many carts
//✔ Same cart → many products
//


//
//@UniqueConstraint(columnNames = {"cart_id", "product_id"})
//This enforces:
//One Cart can have many Products
//One Product can be in many Carts
//A product can appear only once per cart
