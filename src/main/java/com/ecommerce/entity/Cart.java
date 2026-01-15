package com.ecommerce.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "carts",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "user_id")
    }
)
public class Cart {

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
     * One user can have ONLY one cart.
     * Cart exists as long as user is active.
     */
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // -----------------
    // Constructors
    // -----------------
    public Cart() {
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
     * Cart ownership is fixed.
     * Cart cannot be transferred between users.
     */
    public void setUser(User user) {
        this.user = user;
    }
}





//👉 One user_id can appear only once in the carts table
//
//So:
//
//user 101 → 1 cart ✅
//
//user 101 → another cart ❌ DB rejects it
