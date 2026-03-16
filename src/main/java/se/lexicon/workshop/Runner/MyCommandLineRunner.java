package se.lexicon.workshop.Runner;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import se.lexicon.workshop.repositories.AddressRepository;
import se.lexicon.workshop.repositories.CategoryRepository;
import se.lexicon.workshop.repositories.CustomerRepository;
import se.lexicon.workshop.repositories.UserProfileRepository;
import se.lexicon.workshop.entities.Address;
import se.lexicon.workshop.entities.Customer;
import se.lexicon.workshop.entities.UserProfile;

@Component
public class MyCommandLineRunner implements CommandLineRunner {
    private final AddressRepository addressRepository;
    private final UserProfileRepository userProfileRepository;
    private final CustomerRepository customerRepository;


    public MyCommandLineRunner(AddressRepository addressRepository, UserProfileRepository userProfileRepository, CustomerRepository customerRepository) {
        this.addressRepository = addressRepository;
        this.userProfileRepository = userProfileRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Welcome to E-Commerce System");
        UserProfile userProfile1 = UserProfile.builder()
                .nickname("Paul Reynolds")
                .phoneNumber("7536570")
                .bio("Fullstack student")
                .build();

        Address address1 = Address.builder()
                .city("Växjö")
                .street("Street 99")
                .zipCode("9876")
                .build();

        Customer customer1 = Customer.builder()
                .firstName("Paul")
                .lastName("Reynolds")
                .email("paul.hotmail.se")
                .address(address1)
                .userProfile(userProfile1).build();
        //addressRepository.save(address1);
        //CustomerRepository.save(customer1);
        UserProfile userProfile2 = UserProfile.builder()
                .nickname("Janet Smith")
                .phoneNumber("0788655")
                .bio("Administration employee")
                .build();

        Address address2 = Address.builder()
                .city("Växjö")
                .street("Street 88")
                .zipCode("9876")
                .build();

        Customer customer2 = Customer.builder()
                .firstName("Janet")
                .lastName("Smith")
                .email("janet.hotmail.se")
                .address(address2)
                .userProfile(userProfile2).build();
        //CustomerRepository.save(customer2);
        customerRepository.findAll().forEach(System.out::println);
    }

}
