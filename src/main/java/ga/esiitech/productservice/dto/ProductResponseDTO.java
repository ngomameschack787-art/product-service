package ga.esiitech.productservice.dto;

public record ProductResponseDTO(
        Long id,
        String name,
        String description,
        Double price,
        Long categoryId,
        String categoryName
) {
}
