package com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonValue;

public enum StatusType {
    pending("pending"),
    ordered("ordered"),
    cancelled("cancelled");
    private final String value;

    StatusType(String value) {
        this.value = value;
    }
    //okay this is why it was bugged
    @JsonValue
    public String getValue() {
        return value;
    }
}
