package com.ecommerce.exception;

public class BusinessException extends RuntimeException{
		public BusinessException(String message) {
		super(message);
	}
}


//What this file does
//
//Represents rule violations
//
//Examples:
//
//Cart is empty
//
//Quantity exceeds stock
//
//Invalid order state
//
//📌 Difference from ResourceNotFoundException:
//
//Resource exists ❌ rule failed