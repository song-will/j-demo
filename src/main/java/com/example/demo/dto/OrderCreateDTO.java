package com.example.demo.dto;
public class OrderCreateDTO {
    private String productId;
    private Integer count;

    public OrderCreateDTO() {}
    public String getProductId() {
        return productId;
    }
    public void setProductId(String productId) {
        this.productId = productId;
    }
    public Integer getCount() {
        return count;
    }
    public void setCount(Integer count) {
        this.count = count;
    }
    public OrderCreateDTO(String productId, Integer count) {
        this.productId = productId;
        this.count = count;
    }
}