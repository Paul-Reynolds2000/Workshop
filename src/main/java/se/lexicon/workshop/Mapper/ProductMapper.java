package se.lexicon.workshop.Mapper;

import org.springframework.stereotype.Component;
import se.lexicon.workshop.DTOs.ProductRequest;
import se.lexicon.workshop.DTOs.ProductResponse;
import se.lexicon.workshop.entities.Product;
import se.lexicon.workshop.entities.Category;

@Component


public class ProductMapper {


    public ProductResponse toResponse(Product product) {
        if (product == null) {
            return null;
        }
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory().getName(),
                product.getPrice()
        );
    }
        public Product toEntity(ProductRequest productRequest, Category category) {

            Product product = new Product();
            product.setName(productRequest.ProductName());
            product.setPrice(productRequest.price());
            product.setCategory(category);
            return product;
        }


    }



