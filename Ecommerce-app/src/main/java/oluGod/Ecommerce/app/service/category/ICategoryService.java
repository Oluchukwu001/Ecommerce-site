package oluGod.Ecommerce.app.service.category;

import oluGod.Ecommerce.app.model.Category;

import java.util.List;

public interface ICategoryService {
    Category getByCategoryName(String categoryName);
    Category getByCategoryId(Long categoryId);
    List<Category> categoryList ();
    Category createCategory(Category category);
    Category updateCategory(Category category, Long categoryId);
    void deleteCategory(Long categoryId);

}
