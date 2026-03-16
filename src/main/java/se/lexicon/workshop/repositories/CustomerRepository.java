package se.lexicon.workshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.workshop.entities.Customer;


import java.util.List;
import java.util.Optional;




public interface CustomerRepository extends JpaRepository<Customer, Long> {


    Optional<Customer> findByEmailIgnoreCase(String email);
    List<Customer> findByNameIgnoreCase(String LastName);
    List<Customer> findByAddress_CityIgnoreCase(String city);
    List<Customer> findByFirstName(String FirstName);
    boolean existsByEmailIgnoreCase(String email);



}
