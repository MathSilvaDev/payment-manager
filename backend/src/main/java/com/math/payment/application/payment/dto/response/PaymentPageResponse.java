package com.math.payment.application.payment.dto.response;

import org.springframework.data.domain.Page;

public record PaymentPageResponse (
        Page<PaymentResponse> paymentResponses,
        PaymentValuesResponse paymentValuesResponse
){ }
