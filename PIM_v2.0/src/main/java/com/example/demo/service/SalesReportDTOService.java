package com.example.demo.service;

import com.example.demo.entity.BestSeller;
import com.example.demo.entity.CategorySales;
import com.example.demo.entity.SalesReportDTO;
import com.example.demo.repository.SalesReportDTORepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalesReportDTOService {

    private SalesReportDTORepository salesReportDTORepository;
    private SalesReportDTO report;

    public SalesReportDTOService(SalesReportDTORepository salesReportDTORepository){
        this.salesReportDTORepository=salesReportDTORepository;
    }

    public SalesReportDTO generateReport() {
        List<CategorySales> categorySales = salesReportDTORepository.getSalesPerCategory();
        double revenue = salesReportDTORepository.getTotalRevenue();
        int orders = salesReportDTORepository.getTotalOrderCount();
        List<BestSeller> bestSellers = salesReportDTORepository.getBestSellingProducts();

        return new SalesReportDTO(categorySales, revenue, orders,  bestSellers);
    }
}
