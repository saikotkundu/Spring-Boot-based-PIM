package com.example.demo.api;

import com.example.demo.entity.InvoiceDTO;
import com.example.demo.entity.InvoiceItem;
import com.example.demo.service.InvoiceItemService;
import com.example.demo.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/generate_invoice")
public class InvoiceAPI {

    private InvoiceItemService invoiceItemService;

    public InvoiceAPI(InvoiceItemService invoiceItemService){
        this.invoiceItemService=invoiceItemService;
    }


    @GetMapping("/{user_id}/{order_id}")
    public InvoiceDTO getInvoiceByOrder(@PathVariable int user_id, @PathVariable int order_id) {
        return invoiceItemService.getInvoiceByOrderId(user_id, order_id);
    }

}
