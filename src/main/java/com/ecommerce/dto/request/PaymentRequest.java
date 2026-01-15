package com.ecommerce.dto.request;
public class PaymentRequest {
	
	
	
	private Long orderId;
	
	
	public PaymentRequest() {}
	
	
	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	
	
	
	
//	Why client sends ONLY orderId
//	Client never sends amount
//	Client never sends status
//	Server controls money	
	
	
	
	
	
	
	
}