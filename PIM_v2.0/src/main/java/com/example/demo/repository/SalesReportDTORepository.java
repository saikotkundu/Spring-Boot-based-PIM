package com.example.demo.repository;

import com.example.demo.entity.BestSeller;
import com.example.demo.entity.CategorySales;
import com.example.demo.entity.ProductCategory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SalesReportDTORepository {

    private JdbcTemplate jdbcTemplate;
    public SalesReportDTORepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private final static String TOTAL_REVENUE = "SELECT SUM(total) FROM invoice_items";

    private final static String SALES_PER_CATEGORY ="""
                                                        SELECT p.productCategory, SUM(ii.total)
                                                        FROM invoice_items ii
                                                        JOIN products p ON ii.product_id = p.id
                                                        GROUP BY p.productCategory
                                                    """;

    private final static String NUMBER_OF_ORDER = "SELECT COUNT(*) FROM orders";
    private final static String BEST_SELLING_PRODUCT ="""
                                                        SELECT p.id, p.productName, SUM(ii.quantity) as totalQty
                                                        FROM invoice_items ii
                                                        JOIN products p ON ii.product_id = p.id
                                                        GROUP BY p.id, p.productName
                                                        ORDER BY totalQty DESC
                                                        LIMIT 5
                                                    """;

    // Total Sales Per Category
    public List<CategorySales> getSalesPerCategory() {
        return jdbcTemplate.query(SALES_PER_CATEGORY,
                (rs, rowNum) -> new CategorySales(
                        ProductCategory.valueOf(rs.getString(1)),
                        rs.getDouble(2)
                )
        );
    }

    // Total Revenue
    public double getTotalRevenue() {
        return jdbcTemplate.queryForObject(TOTAL_REVENUE, Double.class);
    }

    //Number of order
    public int getTotalOrderCount() {
        return jdbcTemplate.queryForObject(NUMBER_OF_ORDER, Integer.class);
    }

    // Best-Selling Products
    public List<BestSeller> getBestSellingProducts() {
        return jdbcTemplate.query(BEST_SELLING_PRODUCT,
                (rs, rowNum) -> new BestSeller(
                        rs.getInt("id"),
                        rs.getString("productName"),
                        rs.getInt("totalQty")
                )
        );
    }

}
