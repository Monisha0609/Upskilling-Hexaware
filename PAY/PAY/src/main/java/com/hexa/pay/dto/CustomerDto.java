package com.hexa.pay.dto;

import com.hexa.pay.enums.AccountType;
import org.springframework.stereotype.Component;

@Component
public class CustomerDto {



    private int customerId;
    private String name;
    private String city;

    public AccountDto getAccountDto() {
        return accountDto;
    }

    public void setAccountDto(AccountDto accountDto) {
        this.accountDto = accountDto;
    }

    private AccountDto accountDto;


    public CustomerDto(int customerId, String name, String city) {
        this.customerId = customerId;
        this.name = name;
        this.city = city;
    }



    public CustomerDto() {
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }







}
