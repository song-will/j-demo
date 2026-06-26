package com.example.demo.vo;
public class OrderVO {
    private String id;
    private String productId;
    private Integer count;
    public String status;

    public OrderVO(String id, String productId, Integer count, String status) {
        this.id = id;
        this.productId = productId;
        this.count = count;
        this.status = status;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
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
}