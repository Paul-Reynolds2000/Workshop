package se.lexicon.workshop.Controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import se.lexicon.workshop.DTOs.ProductRequest;
import se.lexicon.workshop.DTOs.ProductResponse;
import se.lexicon.workshop.Service.ProductService;


public class ProductController {

    private final ProductService productService;

    public ProductController (ProductService productService) {
        this.productService = productService;
    }
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest productRequest) {
        ProductResponse productResponse = productService.createProduct(productRequest);
        return ResponseEntity.ok(productResponse);
        }
    }




