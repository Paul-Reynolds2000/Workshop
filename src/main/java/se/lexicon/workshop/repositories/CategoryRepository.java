package se.lexicon.workshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.workshop.entities.Category;


import java.util.List;







public interface CategoryRepository extends JpaRepository<Category,Long> {


    List<Category> findByNameIgnoreCase(String categoryName);
    Boolean existsByNameIgnoreCase(String categoryName);
    List<Category> findByNameContainingIgnoreCase(String categoryName);
    Long countBy();
    
}
