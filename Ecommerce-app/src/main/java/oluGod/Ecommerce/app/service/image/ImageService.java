package oluGod.Ecommerce.app.service.image;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.dto.ImageDto;
import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
import oluGod.Ecommerce.app.model.Image;
import oluGod.Ecommerce.app.model.Product;
import oluGod.Ecommerce.app.repository.ImageRepository;
import oluGod.Ecommerce.app.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ImageService implements IImageService {

    private final ImageRepository imageRepository;
    private final ProductService productService;
    @Override
    public Image getImageById(Long imageId) {
        return imageRepository.findById(imageId).orElseThrow(()->new RuntimeException("No image found for Id"+imageId));
    }

    @Override
    public void deleteByImageId(Long imageId) {
        imageRepository.findById(imageId).ifPresentOrElse(imageRepository::delete,()->{
            throw new RuntimeException("not found image with id"+ imageId);
        });

    }

    @Override
    public List<ImageDto> saveImages(List<MultipartFile> files, Long productId) {
        Product product=productService.getProduct(productId);
        List<ImageDto> savedImageDto=new ArrayList<>();
        for (MultipartFile  file:files){
            try{
                Image image=new Image();
                image.setImageName(file.getOriginalFilename());
                image.setImageType(file.getContentType());
                image.setImage(new SerialBlob(file.getBytes()));
                image.setProduct(product);

//                image url
                String downloadUrl="api/v1/images/image/download/"+image.getImageId();
                image.setDownLoadUrl(downloadUrl);
                Image savedimage=imageRepository.save(image);
                savedimage.setDownLoadUrl("api/v1/images/image/download/"+savedimage.getImageId());
                imageRepository.save(savedimage);

//                Response to the user
                ImageDto imageDto=new ImageDto();
                imageDto.setImageId(savedimage.getImageId());
                imageDto.setImageName(savedimage.getImageName());
                imageDto.setDownLoadUrl(savedimage.getDownLoadUrl());
                savedImageDto.add(imageDto);


            }catch (IOException | SQLException e){
                throw new RuntimeException(e.getMessage());

            }
        }
        return savedImageDto;
    }

    @Override
    public void updateImage(MultipartFile file, Long imageId) {
        try {
            Image image=getImageById(imageId);
            image.setImageName(file.getOriginalFilename());
            image.setImageType(file.getContentType());
            image.setImage(new SerialBlob(file.getBytes()));
            imageRepository.save(image);

        } catch (RuntimeException | SQLException | IOException e) {
            throw new RuntimeException(e.getMessage());
        }

    }


    @Override
    public Image getImageByProductId(Long productId) {
        return imageRepository.findFirstByProduct_ProductId(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found for product ID: " + productId));
    }

}
