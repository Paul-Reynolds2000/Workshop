package se.lexicon.workshop.Service;

import se.lexicon.workshop.Exceptions.DuplicateKeyException;


import java.util.List;




public interface CategoryService {

    CategoryResponse createCategory(String name) throws DuplicateKeyException;
    List <CategoryResponse> findAll();
}
