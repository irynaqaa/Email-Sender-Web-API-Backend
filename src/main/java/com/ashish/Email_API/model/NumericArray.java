package com.ashish.Email_API.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class NumericArray {
    @JsonProperty("values")
    private Number[] values;
    
    @JsonProperty("length")
    private Integer length;

    public Number[] getValues() {
        return values;
    }

    public void setValues(Number[] values) {
        this.values = values;
        this.length = values.length;
    }

    public Integer getLength() {
        return length;
    }
}