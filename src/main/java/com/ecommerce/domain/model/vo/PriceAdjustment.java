package com.ecommerce.domain.model.vo;

import java.math.BigDecimal;

public class PriceAdjustment {
    private String type;
    private String code;
    private BigDecimal amount;
    private String description;

    public PriceAdjustment() {};
    public PriceAdjustment(String type, String code, BigDecimal amount, String description) {
        this.type = type;
        this.code = code;
        this.amount = amount;
        this.description = description;
    }
}
