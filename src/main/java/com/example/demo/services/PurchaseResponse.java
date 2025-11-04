package com.example.demo.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class PurchaseResponse {
    @JsonProperty("orderTrackingNumber") //yes I am a little paranoid
    private final String orderTrackingNumber;
}
