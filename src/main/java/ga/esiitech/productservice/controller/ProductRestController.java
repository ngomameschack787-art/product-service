package ga.esiitech.productservice.controller;

import ga.esiitech.productservice.dto.PageDTO;
import ga.esiitech.productservice.dto.ProductRequestDTO;
import ga.esiitech.productservice.dto.ProductResponseDTO;
import ga.esiitech.productservice.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductRestController {

    private final ProductService productService;

    public ProductRestController(ProductService productService) {
        this.productService = productService;
    }

    // POST /api/v1/products : créer un produit (réponse 201 Created)
    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO dto){
        ProductResponseDTO createdProduct = productService.createProduct(dto);
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    // PUT /api/v1/products/{id} : modifier un produit
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable Long id,
                                                            @Valid @RequestBody ProductRequestDTO dto)
    {
        ProductResponseDTO updatedProduct = productService.updateProduct(id, dto);
        return ResponseEntity.ok(updatedProduct);
    }

    // GET /api/v1/products/all : lire TOUS les produits (à éviter en production, voir pagination)
    @GetMapping("/all")
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        List<ProductResponseDTO> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    // GET /api/v1/products/{id} : lire un produit
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
        ProductResponseDTO product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    // GET /api/v1/products?page=0&size=20 : lire une page de produits (recommandé en production)
    @GetMapping
    public ResponseEntity<PageDTO<ProductResponseDTO>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        PageDTO<ProductResponseDTO> productsPage = productService.getAllProducts(page, size);
        return ResponseEntity.ok(productsPage);
    }

    // GET /api/v1/products/search?keyword=clavier : rechercher par mot-clé
    @GetMapping("/search")
    public ResponseEntity<PageDTO<ProductResponseDTO>> searchProducts(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        PageDTO<ProductResponseDTO> productsPage = productService.searchProducts(keyword, page, size);
        return ResponseEntity.ok(productsPage);
    }

    // DELETE /api/v1/products/{id} : supprimer un produit (réponse 204 No Content)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductById(@PathVariable Long id) {
        productService.deleteProductById(id);
        return ResponseEntity.noContent().build();
    }

    // DELETE /api/v1/products : supprimer TOUS les produits (démonstration uniquement)
    @DeleteMapping
    public ResponseEntity<Void> deleteAllProducts() {
        productService.deleteAllProducts();
        return ResponseEntity.noContent().build();
    }
}
