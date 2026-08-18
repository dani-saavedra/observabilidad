package co.edu.unisabana.serviceb.controller;

import co.edu.unisabana.serviceb.model.Customer;
import co.edu.unisabana.serviceb.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Long id) {

        Customer customer = customerService.getCustomer(id);
        return ResponseEntity.ok(customer);
    }
}
