package com.example.demo.entity;

public class CategorySales {
    public ProductCategory category;
    public double totalSales;

    public CategorySales(ProductCategory category, double totalSales) {
        this.category = category;
        this.totalSales = totalSales;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }

    public double getTotalSales() {
        return totalSales;
    }
}