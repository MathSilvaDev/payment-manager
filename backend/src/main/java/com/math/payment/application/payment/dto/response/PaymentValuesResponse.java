package com.math.payment.application.payment.dto.response;

import java.math.BigDecimal;

public record PaymentValuesResponse(
        BigDecimal totalAmount,
        BigDecimal totalCalculatedAmount
) { }
