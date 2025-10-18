package com.hexa.pay.controller;

import com.hexa.pay.dto.CustomerDto;
import com.hexa.pay.model.Customer;
import com.hexa.pay.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {



    @Autowired
    private CustomerService customerService;

    @PostMapping("/add")
    public Customer postCustomer(@RequestBody Customer customer){
        return customerService.add(customer);
    }

    /*@PostMapping("/addDetails")
    public Customer addCustomerWithAccount(@Valid @RequestBody CustomerDto customerDto){
        return customerService.addCustomerWithAccount(customerDto);
    }*/
}
