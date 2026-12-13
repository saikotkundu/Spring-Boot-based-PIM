package com.example.demo.entity;

public class BestSeller {
    public int productId;
    public String productName;
    public int totalQuantity;

    public BestSeller(int productId, String productName, int totalQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.totalQuantity = totalQuantity;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setTotalQuantity(int totalQuantity){
        this.totalQuantity=totalQuantity;
    }
    public int getTotalQuantity(){
        return totalQuantity;
    }
}