package se.lexicon.workshop.Service;

import se.lexicon.workshop.DTOs.CustomerRequest;
import se.lexicon.workshop.DTOs.CustomerResponse;
import se.lexicon.workshop.Exceptions.ResourceNotFoundException;



public interface CustomerService {

    public CustomerResponse register(CustomerRequest request);
    public CustomerResponse findById(Long id) throws ResourceNotFoundException;
    public CustomerResponse update(Long id,CustomerRequest request) throws ResourceNotFoundException;
}
