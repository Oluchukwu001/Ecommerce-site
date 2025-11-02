package oluGod.Ecommerce.app.controller;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.Request.ProductRequest;
import oluGod.Ecommerce.app.Response.ApiResponse;
import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
import oluGod.Ecommerce.app.model.Category;
import oluGod.Ecommerce.app.model.Product;
import oluGod.Ecommerce.app.service.ProductService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("${api.prefix}/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse> addProduct(@RequestBody ProductRequest productRequest){
        try {
            if(productRequest!=null) productService.addProduct(productRequest);
            return ResponseEntity.ok(new ApiResponse("product created successfully",null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ApiResponse(e.getMessage(),HttpStatus.FORBIDDEN));
        }
    }


    @PutMapping("/{productId}/")
    public ResponseEntity<ApiResponse> updateProduct(@PathVariable Long productId, @RequestBody ProductRequest request){
        try {
            Product product =productService.getProduct(productId);
            if(product!=null) productService.editProduct(productId,request);
            return ResponseEntity.ok(new ApiResponse("updated success",null));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),NOT_FOUND));
        }
    }


    @PutMapping("/{productId}")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable Long productId){
        try {
            productService.deleteProduct(productId);
            return ResponseEntity.ok(new ApiResponse("delete success",null));
        } catch (ResourceNotFoundException e) {
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(e.getMessage(),HttpStatus.NOT_FOUND));
        }

    }


    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse> getProductById(@PathVariable Long productId){
        try {
            Product product=productService.getProduct(productId);
            return ResponseEntity.ok(new ApiResponse("found",product));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),NOT_FOUND));
        }
    }


    @GetMapping
    public ResponseEntity<ApiResponse> getAllProduct(){
        try {
            return ResponseEntity.ok(new ApiResponse("products",productService.getProducts()));

        } catch (RuntimeException e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(),null));
        }
    }

    @GetMapping("/product/name_brand")
    public ResponseEntity<ApiResponse>getProductByNameAndBrand(@RequestParam String productName,@RequestParam String brand){
        try {
            List<Product> products=productService.getByProductNameAndBrand(productName,brand);
            if(products.isEmpty()) return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse("No products found",null));
            return ResponseEntity.ok(new ApiResponse("product Found",products));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Error",e.getMessage()));
        }
    }

    @GetMapping("/product/category_brand")
    public ResponseEntity<ApiResponse>getProductByCategoryAndBrand(@RequestParam String category, @RequestParam String brand){
        try {
            List<Product> products=productService.getByCategoryAndBrand(category,brand);
            if(products.isEmpty()) return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse("No products found",null));
            return ResponseEntity.ok(new ApiResponse("product Found",products));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Error",e.getMessage()));
        }
    }
    @GetMapping("/product/name")
    public ResponseEntity<ApiResponse>getProductByName(@RequestParam String productName){
        try {
            List<Product> products=productService.getProductByName(productName);
            if(products.isEmpty()) return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse("No products found",null));
            return ResponseEntity.ok(new ApiResponse("product Found",products));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Error",e.getMessage()));
        }
    }

    @GetMapping("/product/brand")
    public ResponseEntity<ApiResponse>getProductByBrand(@RequestParam String brand){
        try {
            List<Product> products=productService.getProductByBrand(brand);
            if(products.isEmpty()) return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse("No products found",null));
            return ResponseEntity.ok(new ApiResponse("product Found",products));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Error",e.getMessage()));
        }
    }

    @GetMapping("/product/category")
    public ResponseEntity<ApiResponse>getProductByCategory(@RequestParam String category){
        try {
            List<Product> products=productService.getProductByCategory(category);
            if(products.isEmpty()) return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse("No products found",null));
            return ResponseEntity.ok(new ApiResponse("product Found",products));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Error",e.getMessage()));
        }
    }






}
