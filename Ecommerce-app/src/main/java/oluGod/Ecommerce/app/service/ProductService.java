package oluGod.Ecommerce.app.service;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.Request.ProductRequest;
import oluGod.Ecommerce.app.dto.ProductDto;
import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
import oluGod.Ecommerce.app.model.Category;
import oluGod.Ecommerce.app.model.Image;
import oluGod.Ecommerce.app.model.Product;
import oluGod.Ecommerce.app.repository.CategoryRepo;
import oluGod.Ecommerce.app.repository.ImageRepository;
import oluGod.Ecommerce.app.repository.ProductRepo;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;


import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepo repo;
    private final ImageRepository imageRepository;
    private final CategoryRepo categoryRepo;
    private final ModelMapper modelmapper;


    public Product addProduct(ProductRequest request){

        Category category= Optional.ofNullable(categoryRepo.findByCategoryName(request.getCategory()))
                .orElseGet(()->{
                    Category newCategory=new Category();
                    newCategory.setCategoryName(request.getCategory());
                    return categoryRepo.save(newCategory);
                });
        request.setCategory(category.getCategoryName());
        return repo.save(createProduct(request,category));


    }
    private Product createProduct(ProductRequest product, Category category){
        Product product1=new Product();
        product1.setProductName(product.getProductName());
        product1.setCategory(category);
        product1.setDescription(product.getDescription());
        product1.setSize(product.getSize());
        product1.setPrice(product.getPrice());
        product1.setTotalInStock(product.getTotalInStock());
        product1.setBrand(product.getBrand());
        return product1;
    }

    public Product getProduct(Long productId){
        return repo.findById(productId).orElseThrow(()-> new ResourceNotFoundException("not found"));
    }


    public List<Product>  getProducts(){

        try {
            return repo.findAll();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public Product editProduct(Long productId,ProductRequest product){
        Product foundProduct =getProduct(productId);
        Category category=Optional.ofNullable(categoryRepo.findByCategoryName(product.getCategory())).orElseGet(()->{
            Category newCate=new Category();
            newCate.setCategoryName(product.getCategory());
            return categoryRepo.save(newCate);
        });
        if(product.getProductName()!=null ){
            foundProduct.setProductName(product.getProductName());
        }
        if(product.getCategory()!=null ){
            foundProduct.setCategory(category);
        }
        if (product.getPrice()!=null ){
            foundProduct.setPrice(product.getPrice());
        }
        if(product.getSize()!=null ){
            foundProduct.setSize(product.getSize());
        }
        if(product.getTotalInStock()>0  ){
            foundProduct.setTotalInStock(product.getTotalInStock());
        }
        if(product.getDescription()!=null ){
            foundProduct.setDescription(product.getDescription());
        }
        if(product.getBrand()!=null ){
            foundProduct.setBrand(product.getBrand());
        }

        return repo.save(foundProduct);
    }


    public void deleteProduct(Long productId){
        repo.deleteById(productId);
    }


    public List<Product> getByProductNameAndBrand(String productName,String brand){
        return repo.findByProductNameAndBrand(productName, brand);
    }
    public List<Product> getByCategoryAndBrand( String category,String brand){
        return repo.findByCategory_CategoryNameAndBrand(category, brand);
    }

    public List<Product> getProductByName(String name){
        return repo.findByProductName(name);
    }

    public List<Product> getProductByBrand(String brand){
        return repo.findByBrand(brand);
    }
    public List<Product> getProductByCategory(String category){
        return repo.findByCategory_CategoryName(category);
    }

//    public ProductDto convertProductToProductDto(Product product){
//        ProductDto productDto=modelmapper.map(product,ProductDto.class);
//        List<Image> imageList= imageRepository.findByProductId( product.getProductId());
//    }

    public Product saveProduct(Product product){
        return repo.save(product);
    }
    public Product getProductById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
    }


}
