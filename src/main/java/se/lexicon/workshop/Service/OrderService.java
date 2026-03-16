package se.lexicon.workshop.Service;


import se.lexicon.workshop.DTOs.OrderRequest;
import se.lexicon.workshop.DTOs.OrderResponse;
import se.lexicon.workshop.Exceptions.ResourceNotFoundException;



public interface OrderService {

    public OrderResponse placeOrder(OrderRequest orderRequest) throws ResourceNotFoundException;


}
