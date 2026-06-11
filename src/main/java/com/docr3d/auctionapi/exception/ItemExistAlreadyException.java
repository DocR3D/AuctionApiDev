package com.docr3d.auctionapi.exception;

public class ItemExistAlreadyException extends RuntimeException {
    public ItemExistAlreadyException(String message) {
        // Appelle le constructeur de RuntimeException
        super(message);
    }
}
