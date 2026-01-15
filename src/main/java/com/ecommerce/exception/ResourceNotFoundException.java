package com.ecommerce.exception;
public class ResourceNotFoundException extends RuntimeException{
	
	
	
	
	public ResourceNotFoundException(String message) {
		super(message);
	}
}



//Used when data does not exist
//
//Examples:
//
//Product not found
//
//Order not found
//
//Category not found
//Interview line:
//
//“I use custom exceptions to represent domain-specific failures.”