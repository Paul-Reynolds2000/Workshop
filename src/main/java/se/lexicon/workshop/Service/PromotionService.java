package se.lexicon.workshop.Service;

import se.lexicon.workshop.entities.Product;
import se.lexicon.workshop.entities.Promotion;


import java.util.List;





public interface PromotionService {
    List<Promotion> getActivePromotion();
    double calculateDiscount(Product product);
}
