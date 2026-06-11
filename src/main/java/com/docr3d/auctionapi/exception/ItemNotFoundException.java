package com.docr3d.auctionapi.exception;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String message) {
        // Appelle le constructeur de RuntimeException
        super(message);
    }
}
