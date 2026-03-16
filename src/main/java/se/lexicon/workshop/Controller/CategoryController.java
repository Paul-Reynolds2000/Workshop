package se.lexicon.workshop.Controller;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.ResponseEntity;
import se.lexicon.ecommerceworkshop.DTOs.categoryDTO.CategoryResponse;
import se.lexicon.ecommerceworkshop.exceptions.DuplicateKeyException;
import se.lexicon.ecommerceworkshop.exceptions.ResourceNotFoundException;
import se.lexicon.ecommerceworkshop.service.CategoryService;




public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public ResponseEntity<CategoryResponse> create(String categoryname) throws DuplicateKeyException {

        se.lexicon.workshop.Controller.CategoryResponse categoryResponse = categoryService.create(categoryname);
            return ResponseEntity.ok(categoryResponse);

        }
    }
}
