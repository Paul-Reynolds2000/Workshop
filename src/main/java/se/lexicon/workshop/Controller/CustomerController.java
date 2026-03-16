package se.lexicon.workshop.Controller;


import org.springframework.http.httpStatus.PostM;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.lexicon.workshop.Service.Impl.CustomerService;

@RestController
@RequestMapping("/api/v1/customers")




public class CustomerController {

    public final CustomerService customerService;


    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }





}
