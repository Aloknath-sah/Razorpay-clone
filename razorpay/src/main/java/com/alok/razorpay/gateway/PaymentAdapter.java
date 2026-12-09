package com.alok.razorpay.payment.gateway;

import com.alok.razorpay.payment.gateway.dto.PaymentRequest;
import com.alok.razorpay.payment.gateway.dto.PaymentResult;

import java.util.UUID;

public interface PaymentAdapter {

    PaymentResult initiate(PaymentRequest request);

    PaymentResult capture(UUID paymentId);
}
