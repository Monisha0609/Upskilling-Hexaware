package com.hexa.trs.service;

import com.hexa.trs.dto.CustomerDto;
import com.hexa.trs.enums.TicketPriority;
import com.hexa.trs.mapper.CustomerMapper;
import com.hexa.trs.model.Customer;
import com.hexa.trs.repository.CustomerRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public CustomerService(CustomerRepository customerRepository,
                           CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    public Customer add(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<?> getInfo(int page, int size) {
        Pageable pageable =  PageRequest.of(page,size);

        List<CustomerDto> list = customerRepository.getCustomerInfoWithTicketCounts(TicketPriority.HIGH, pageable);
//        List<CustomerDto> listDto =  customerMapper.fromEntityListToDtoList(list);
        return list;
    }

    public Customer getById(int customerId) {
        return customerRepository
                .findById(customerId)
                .orElseThrow(()->new RuntimeException("Invalid Customer Id"));
    }
}