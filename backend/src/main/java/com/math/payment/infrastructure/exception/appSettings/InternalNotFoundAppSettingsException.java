package com.math.payment.infrastructure.exception.appSettings;

public class InternalNotFoundAppSettingsException extends RuntimeException {

    public InternalNotFoundAppSettingsException(String message) {
        super(message);
    }

    public InternalNotFoundAppSettingsException(){
        super("INTERNAL ERROR IN APP-SETTINGS DATA");
    }
}
