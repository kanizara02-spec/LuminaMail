package com.Minimail.backend.dto;

public class ForwardMailRequest {

    private String receiverEmail;

    public ForwardMailRequest() {
    }

    public String getReceiverEmail() {
        return receiverEmail;
    }

    public void setReceiverEmail(String receiverEmail) {
        this.receiverEmail = receiverEmail;
    }

}