package com.ecommerce.dto.response;
public class OrderItemResponse{
	private String productName;
	private double Price;
	private int quantity;

	public OrderItemResponse()
	{
		//default constructor
	}
	
	public String getProductName() {
		return productName;
	}
   public void setProductName(String productName) {
	   this.productName = productName;
   }
public double getPrice() {
	return Price;
	
}
public void setPrice(double price) {
	Price = price;	
}
public int getQuantity() {
	return quantity;
}

public void setQuantity(int quantity)
{
	this.quantity = quantity;
}
}