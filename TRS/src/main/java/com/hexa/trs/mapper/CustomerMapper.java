package com.hexa.trs.mapper;

import com.hexa.trs.dto.CustomerDto;
import com.hexa.trs.model.Customer;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CustomerMapper {

    public CustomerDto fromEntityToDto(Customer customer){ //single object conversion
        CustomerDto dto = new CustomerDto(
                customer.getId(),
                customer.getName(),
                customer.getCity()
        );
        return dto;
    }

    public List<CustomerDto> fromEntityListToDtoList(List<Customer> list){ //list to list conversion
        List<CustomerDto> listDto = new ArrayList<>();
        list.forEach(c->{
            CustomerDto dto = fromEntityToDto(c);
            listDto.add(dto);
        });
        return listDto;
    }
}