package com.alok.razorpay.payment.processor;

import com.alok.razorpay.payment.processor.dto.PaymentProcessorRequest;
import com.alok.razorpay.payment.processor.dto.PaymentProcessorResponse;

public interface PaymentProcessor {

    PaymentProcessorResponse charge(PaymentProcessorRequest request);

}
