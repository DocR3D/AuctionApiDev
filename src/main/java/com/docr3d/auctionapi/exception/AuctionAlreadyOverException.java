package com.docr3d.auctionapi.exception;

public class AuctionAlreadyOverException extends RuntimeException {
    public AuctionAlreadyOverException(String message) {
        super(message);
    }

}
