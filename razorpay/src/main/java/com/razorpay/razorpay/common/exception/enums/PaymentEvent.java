package com.razorpay.razorpay.common.exception.enums;

public enum PaymentEvent {
    AUTHORIZED_ATTEMPT,
    AUTHORIZED_SUCCESS,
    AUTHORIZED_FAILURE,
    CAPTURED_REQUEST,
    CAPTURED_SUCCESS,
    CAPTURED_FAIL,
    REFUND_INITIATED,
    REFUND_COMPLETED,
    SETTLED,
    CANCELLED,
    CAPTURE_TIMEOUT

}
