package es.codeurjc.practicaweb_vscode.controllers;

import es.codeurjc.practicaweb_vscode.models.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private Map<Long, Customer> customers = new HashMap<>();
    private long nextId = 1;

    @GetMapping
    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable Long id) {
        return customers.get(id);
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        customer.setId(nextId++);
        customers.put(customer.getId(), customer);
        return customer;
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
        customer.setId(id);
        customers.put(id, customer);
        return customer;
    }

    @PatchMapping("/{id}")
    public Customer patchCustomer(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Customer customer = customers.get(id);
        if (customer != null) {
            updates.forEach((key, value) -> {
                switch (key) {
                    case "name":
                        customer.setName((String) value);
                        break;
                    case "email":
                        customer.setEmail((String) value);
                        break;
                }
            });
        }
        return customer;
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        customers.remove(id);
    }
}