package com.example.demo.entity;

import java.util.List;

public class SalesReportDTO {
    private List<CategorySales> categorySales;
    private double totalRevenue;
    private int numberOfOrders;
    private List<BestSeller> bestSellers;

    public SalesReportDTO(List<CategorySales> categorySales, double totalRevenue, int numberOfOrders, List<BestSeller> bestSellers){
        this.categorySales=categorySales;
        this.totalRevenue=totalRevenue;
        this.numberOfOrders=numberOfOrders;
        this.bestSellers=bestSellers;
    }

    public void setCategorySales(List<CategorySales> categorySales){
        this.categorySales=categorySales;
    }
    public List<CategorySales> getCategorySales(){
        return categorySales;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setNumberOfOrders(int numberOfOrders) {
        this.numberOfOrders = numberOfOrders;
    }

    public int getNumberOfOrders() {
        return numberOfOrders;
    }

    public void setBestSellers(List<BestSeller> bestSellers) {
        this.bestSellers = bestSellers;
    }

    public List<BestSeller> getBestSellers() {
        return bestSellers;
    }
}
