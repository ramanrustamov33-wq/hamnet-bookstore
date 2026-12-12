package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.dtos.category.*;
import az.edu.itbrains.hamnet.models.Category;

import java.util.List;

public interface CategoryService {
    boolean createCategory(CategoryCreateDto categoryCreate);
    boolean updateCategory(Long id, CategoryUpdateDto categoryUpdate);
    void deleteCategory(Long id);

    List<CategoryDashboardDto> getDashBoardCategories();

    CategoryUpdateDto getUpdatedCategory(Long id);

    Category getCategoryById(Long categoryId);

    List<CategoryDto> getAllCategories();

    List<CategoryPinnedDto> getPinnedCategories();
}
