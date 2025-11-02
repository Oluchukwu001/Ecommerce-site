package oluGod.Ecommerce.app.service.image;

import oluGod.Ecommerce.app.dto.ImageDto;
import oluGod.Ecommerce.app.model.Image;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IImageService {
    Image getImageById(Long imageId);
    void deleteByImageId(Long imageId);
    List<ImageDto> saveImages(List<MultipartFile> files, Long productId);
    void updateImage(MultipartFile file, Long imageId);
    Image getImageByProductId(Long productId);
}
