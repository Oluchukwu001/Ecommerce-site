package oluGod.Ecommerce.app.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
import oluGod.Ecommerce.app.model.CartItem;
import oluGod.Ecommerce.app.model.Category;
import oluGod.Ecommerce.app.model.Image;
import oluGod.Ecommerce.app.model.WishList;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Data
public class ProductDto {
    private Long productId;

    private String productName;

    private String brand;

    private String description;

    private int totalInStock;

    private BigDecimal price;

    private String imageUrl;

    private String size;

    private Category category;

    private WishList wishList;

    private List<ImageDto> imageList;

    private LocalDateTime createdAt;
}
