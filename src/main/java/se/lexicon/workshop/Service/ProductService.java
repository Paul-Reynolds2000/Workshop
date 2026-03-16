package se.lexicon.workshop.Service;



import se.lexicon.workshop.DTOs.ProductRequest;
import se.lexicon.workshop.DTOs.ProductResponse;
import se.lexicon.workshop.Exceptions.ResourceNotFoundException;


import java.util.List;


public interface ProductService {

    public ProductResponse createProduct(ProductRequest productRequest) throws ResourceNotFoundException;
    public List<ProductResponse> findAll();
    public List<ProductResponse> searchByName(String name);

}
