package ga.esiitech.productservice.service;

import ga.esiitech.productservice.dto.*;

import java.util.List;

public interface CategoryService {

    CategoryResponseDTO createCategory(CategoryRequestDTO dto);
    CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO dto);
    CategoryResponseDTO getCategoryById(Long id);
    List<CategoryResponseDTO> getAllCategories();
    PageDTO<CategoryResponseDTO> getAllCategories(int page, int size);
    PageDTO<CategoryResponseDTO> searchCategories(String keyword, int page, int size);
    void deleteCategoryById(Long id);
    void deleteAllCategories();
}
