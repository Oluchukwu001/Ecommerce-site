package oluGod.Ecommerce.app.service.category;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.exceptions.AlreadyExistException;
import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
import oluGod.Ecommerce.app.model.Category;
import oluGod.Ecommerce.app.repository.CategoryRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService{

    private final CategoryRepo categoryRepo;
    @Override
    public Category getByCategoryName(String categoryName) {
        return categoryRepo.findByCategoryName(categoryName) ;
    }

    @Override
    public Category getByCategoryId(Long categoryId) {
        return categoryRepo.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("category not found"));
    }

    @Override
    public List<Category> categoryList() {
        return categoryRepo.findAll();
    }

    @Override
    public Category createCategory(Category category) {

        return Optional.of(category).filter(c->!categoryRepo.existsByCategoryName(c.getCategoryName()))
                .map(categoryRepo::save).orElseThrow(()->new AlreadyExistException(category.getCategoryName()+" already exists"));
    }



    @Override
    public Category updateCategory(Category category,Long categoryId) {

        return Optional.ofNullable(getByCategoryId(categoryId))
                .map(oldCategory->{
                    oldCategory.setCategoryName(category.getCategoryName());
                    return categoryRepo.save(oldCategory);
                }).orElseThrow(()->new RuntimeException("category not found"));
    }

    @Override
    public void deleteCategory(Long categoryId) {
        categoryRepo.findById(categoryId).ifPresentOrElse(categoryRepo::delete,()->{
            throw new RuntimeException("category not found");
        });

    }

   
}
