package com.tourostad.tourostad.dto;

import java.math.BigDecimal;

public class TourPackageRequest {

    private String title;
    private BigDecimal price;
    private String details;

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}
