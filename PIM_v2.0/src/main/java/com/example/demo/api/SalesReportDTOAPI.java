package com.example.demo.api;

import com.example.demo.entity.SalesReportDTO;
import com.example.demo.service.SalesReportDTOService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sales_report")
public class SalesReportDTOAPI {
    private SalesReportDTOService salesReportDTOService;
    public SalesReportDTOAPI(SalesReportDTOService salesReportDTOService){
        this.salesReportDTOService=salesReportDTOService;
    }

    @GetMapping("/view")
    public SalesReportDTO getReport() {
        return salesReportDTOService.generateReport();
    }

}
