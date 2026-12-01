package com.alok.razorpay.merchant.dto.request;

import com.alok.razorpay.common.enums.Environment;

public record CreateApiKeyRequest(
        Environment environment
) {
}
