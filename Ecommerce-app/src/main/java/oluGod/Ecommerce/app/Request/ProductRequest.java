package oluGod.Ecommerce.app.Request;

import lombok.Data;
import oluGod.Ecommerce.app.model.Category;

import java.math.BigDecimal;

@Data
public class ProductRequest {
    private String productName;
    private String description;
    private String brand;
    private Double price;
    private String category;
    private String size;
    private int totalInStock;
}
