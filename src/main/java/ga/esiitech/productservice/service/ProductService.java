package ga.esiitech.productservice.service;

import ga.esiitech.productservice.dto.PageDTO;
import ga.esiitech.productservice.dto.ProductRequestDTO;
import ga.esiitech.productservice.dto.ProductResponseDTO;

import java.util.List;

public interface ProductService {

    ProductResponseDTO createProduct(ProductRequestDTO dto);
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto);
    ProductResponseDTO getProductById(Long id);
    List<ProductResponseDTO> getAllProducts();
    PageDTO<ProductResponseDTO> getAllProducts(int page, int size);
    PageDTO<ProductResponseDTO> searchProducts(String keyword, int page, int size);
    PageDTO<ProductResponseDTO> getProductsByCategory(Long categoryId, int page, int size);
    void deleteProductById(Long id);
    void deleteAllProducts();

}
