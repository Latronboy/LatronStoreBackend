package com.latron.store.payload.request;

import jakarta.validation.constraints.NotBlank;

public class OrderRequest {
    @NotBlank
    private String paymentMethod;

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}
