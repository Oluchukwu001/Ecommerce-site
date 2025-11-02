package oluGod.Ecommerce.app.repository;

import oluGod.Ecommerce.app.model.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ImageRepository extends JpaRepository<Image,Long> {
    List<Image> findByProductProductId(Long productId);
    Optional<Image> findFirstByProduct_ProductId(Long productId);
}
