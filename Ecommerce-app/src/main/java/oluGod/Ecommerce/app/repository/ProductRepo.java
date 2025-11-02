package oluGod.Ecommerce.app.repository;

import oluGod.Ecommerce.app.model.Category;
import oluGod.Ecommerce.app.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long> {
    List<Product> findByProductNameAndBrand(String productName, String brand);
    List<Product> findByCategory_CategoryNameAndBrand(String category, String brand);
    List<Product> findByProductName(String productName);
    List<Product> findByBrand(String brand);
    List<Product> findByCategory_CategoryName(String category);
}
