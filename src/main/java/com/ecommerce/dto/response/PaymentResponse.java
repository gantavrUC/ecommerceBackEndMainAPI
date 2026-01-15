package com.ecommerce.dto.response;

public class PaymentResponse {

    private String status;
    private String paymentRef;
    private String message;

    public PaymentResponse() {}

    public PaymentResponse(String status, String paymentRef, String message) {
        this.status = status;
        this.paymentRef = paymentRef;
        this.message = message;
    }

    public String getStatus() { return status; }
    public String getPaymentRef() { return paymentRef; }
    public String getMessage() { return message; }
}
