package com.ecommerce.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "categories")

public class Category {
	
	//primary key
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;
	
	//category name 
	@Column(nullable = false, unique = true)
	private String name;
	
	//soft disable instead of delete 
	@Column (nullable = false)
	private boolean active  = true;
	
	
	//-----------------	
	// Constructors
	//-----------------	
	public Category() {
		// Default constructor required by JPA
	}
	
	
	//-----------------
	
	// Getters & Setters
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
     * Category names should be meaningful:
     * "Electronics", "Books", "Clothing"
     */
	
	
	
	
	public void setName(String name) {
		this.name = name;
	}

	
	public boolean isActive() {
		return active;
	}
	
	
	 /*
     * Instead of deleting categories,
     * we disable them to preserve product history
     */
	
	
	
	public void setActive(boolean active) {
		this.active = active;
	}
	
	
	
}