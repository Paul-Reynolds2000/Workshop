package se.lexicon.workshop.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.workshop.entities.Address;

import java.util.List;



public interface AddressRepository extends JpaRepository<Address,Long> {
    List<Address> findByZipcode(String zipcode);

    List<Address> findByCityIgnoreCase(String city);

    List<Address> findByStreetContainingIgnoreCase(String street);

}
