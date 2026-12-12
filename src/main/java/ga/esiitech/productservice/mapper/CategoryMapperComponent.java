package ga.esiitech.productservice.mapper;

import ga.esiitech.productservice.dto.CategoryRequestDTO;
import ga.esiitech.productservice.dto.CategoryResponseDTO;
import ga.esiitech.productservice.dto.PageDTO;
import ga.esiitech.productservice.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CategoryMapperComponent {

    public Category fromCategoryRequestDTO(CategoryRequestDTO dto){
        Category category = new Category();
        category.setName(dto.name());
        category.setDescription(dto.description());
        return category;
    }

    public CategoryResponseDTO fromCategory(Category category){
        return new CategoryResponseDTO(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }

    public List<CategoryResponseDTO> fromCategories(List<Category> categories){
        List<CategoryResponseDTO> responseDTOS = new ArrayList<>();
        for(Category category: categories){
            CategoryResponseDTO dto = fromCategory(category);
            responseDTOS.add(dto);
        }

        return responseDTOS;
    }

    public PageDTO<CategoryResponseDTO> fromCategories(Page<Category> categories){
        List<CategoryResponseDTO> contents = fromCategories(categories.getContent());
        return new PageDTO<>(categories, contents);
    }
}
